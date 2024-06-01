package com.xuecheng.content.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xuecheng.base.exception.XueChengPlusException;
import com.xuecheng.content.mapper.TeachplanMapper;
import com.xuecheng.content.mapper.TeachplanMediaMapper;
import com.xuecheng.content.model.Teachplan;
import com.xuecheng.content.model.TeachplanMedia;
import com.xuecheng.content.model.dto.SaveTeachplanDto;
import com.xuecheng.content.model.dto.TeachplanDto;
import com.xuecheng.content.service.TeachplanService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @CLassName :   TeachplanServiceImpl
 * @description :
 * @Date :  2024/5/22 23:12
 * @Created BxSmecta
 */
@Service
public class TeachplanServiceImpl implements TeachplanService {

    @Autowired
    private TeachplanMapper teachplanMapper;
    @Autowired
    private TeachplanMediaMapper teachplanMediaMapper;

    @Override
    public List<TeachplanDto> queryTreeNodes(Long courseId) {
        return teachplanMapper.selectTreeNodes(courseId);
    }

    @Override
    public void saveTeachplan(SaveTeachplanDto teachplanDto) {
        Long teachplanId = teachplanDto.getId();
        if(teachplanId == null){
            //添加课程计划
            Teachplan teachplan = new Teachplan();
            BeanUtils.copyProperties(teachplanDto,teachplan);
            teachplan.setOrderby(getInteger(teachplan)+1);
            teachplanMapper.insertTeachplan(teachplan);
        }else{
            //修改课程计划
            Teachplan teachplan = new Teachplan();
            BeanUtils.copyProperties(teachplanDto,teachplan);
            teachplanMapper.updateById(teachplan);
        }
    }

    @Override
    public void moveTeachplan(String moveType, Long id) {
        boolean extracted = extracted(moveType, id);
        if (!extracted) {
            XueChengPlusException.cast("到顶或到底了");
        }
        if (moveType.equals("moveup")) {
            //上移
            Teachplan teachplan = teachplanMapper.selectById(id);
            LambdaQueryWrapper<Teachplan> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper
                    .eq(Teachplan::getParentid, teachplan.getParentid())
                    .lt(Teachplan::getOrderby,teachplan.getOrderby())
                    .orderByDesc(Teachplan::getOrderby)
                    .last("LIMIT 1");
            Teachplan teachplan2 = teachplanMapper.selectOne(lambdaQueryWrapper);
            Integer orderby = teachplan.getOrderby();
            Integer orderby2 = teachplan2.getOrderby();
            teachplan.setOrderby(orderby2);
            teachplan2.setOrderby(orderby);
            int i = teachplanMapper.updateById(teachplan);
            int i2 = teachplanMapper.updateById(teachplan2);
            if ((i+i2)<2){
                XueChengPlusException.cast("操作失败");
            }
        }  if (moveType.equals("movedown")){
            //下移
            Teachplan teachplan = teachplanMapper.selectById(id);
            LambdaQueryWrapper<Teachplan> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper
                    .eq(Teachplan::getParentid, teachplan.getParentid())
                    .gt(Teachplan::getOrderby,teachplan.getOrderby())
                    .orderByAsc(Teachplan::getOrderby)
                    .last("LIMIT 1");
            Teachplan teachplan2 = teachplanMapper.selectOne(lambdaQueryWrapper);
            Integer orderby2 = teachplan2.getOrderby();
            Integer orderby = teachplan.getOrderby();
            teachplan.setOrderby(orderby2);
            teachplan2.setOrderby(orderby);
            int i = teachplanMapper.updateById(teachplan);
            int i2 = teachplanMapper.updateById(teachplan2);
            if ((i+i2)<2){
                XueChengPlusException.cast("操作失败");
            }
        }
    }

    @Override
    public void removeTeachplan(Long id) {
        //判断删除的章节的级别
        Teachplan teachplan = teachplanMapper.selectById(id);
        Integer grade = teachplan.getGrade();
        if(grade == 1){
            ///判断下一级是否存在章节
            LambdaQueryWrapper<Teachplan> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(Teachplan::getParentid, id);
            Integer integer = Integer.parseInt(teachplanMapper.selectCount(lambdaQueryWrapper).toString());
            if (integer > 0) {
                //还存在有章节不能删除
                XueChengPlusException.cast("该章节还有小节存在，不能删除");
            } else {
                int i = teachplanMapper.deleteById(id);
                if (i < 0) {
                    XueChengPlusException.cast("删除失败");
                }
            }
        }else{
            //删除课程计划
            int i = teachplanMapper.deleteById(id);
            //删除课程计划绑定媒资信息
            LambdaQueryWrapper<TeachplanMedia> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(TeachplanMedia::getTeachplanId, id);
            Integer integer = Integer.parseInt(teachplanMediaMapper.selectCount(lambdaQueryWrapper).toString());//查找出数量
            int delete = teachplanMediaMapper.delete(lambdaQueryWrapper);
            if (i != 1 || delete != integer) {
                XueChengPlusException.cast("删除失败");
            }
        }
    }

    @Override
    public Teachplan getTeachplan(Long teachplanMediaId) {
        TeachplanMedia teachplanMedia = teachplanMediaMapper.selectOne(new LambdaQueryWrapper<TeachplanMedia>().eq(TeachplanMedia::getId, teachplanMediaId));
        Long teachplanId = teachplanMedia.getTeachplanId();
        Teachplan teachplan = teachplanMapper.selectById(teachplanId);
        return teachplan;
    }

    //获取排序的序号
    private Integer getInteger(Teachplan teachplan) {
        LambdaQueryWrapper<Teachplan> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Teachplan::getParentid, teachplan.getParentid());
        lambdaQueryWrapper.eq(Teachplan::getGrade, teachplan.getGrade());
        Integer integer =Integer.parseInt(teachplanMapper.selectCount(lambdaQueryWrapper).toString());
        return integer;
    }

    //判断是否合法（是否是最上面或者最下面）
    private boolean extracted(String moveType, Long id) {
        if (moveType.equals("moveup")) {
            Teachplan teachplan = teachplanMapper.selectById(id);
            Integer orderby = teachplan.getOrderby();
            if (orderby == 1) {
                return false;
            } else {
                return true;
            }
        }
        else  {
            Teachplan teachplan = teachplanMapper.selectById(id);
            Integer orderby = teachplan.getOrderby();
            LambdaQueryWrapper<Teachplan> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(Teachplan::getParentid, teachplan.getParentid());
            int integer = Integer.parseInt(teachplanMapper.selectCount(lambdaQueryWrapper).toString());
            if (integer == orderby) {
                return false;
            } else {
                return true;
            }
        }
    }
}

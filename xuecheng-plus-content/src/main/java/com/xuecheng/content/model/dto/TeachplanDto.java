package com.xuecheng.content.model.dto;

import com.xuecheng.content.model.Teachplan;
import com.xuecheng.content.model.TeachplanMedia;
import lombok.Data;

import java.util.List;

/**
 * @CLassName :   TeachplanDto
 * @description :
 * @Date :  2024/5/22 22:33
 * @Created BxSmecta
 */
@Data
public class TeachplanDto extends Teachplan {

    TeachplanMedia teachplanMedia;

    List<TeachplanDto> teachPlanTreeNodes;
}

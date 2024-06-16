package com.xuecheng.base.feign;

import org.springframework.stereotype.Component;

/**
 * <p>
 *  视频审核容错处理类
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/6
 */
@Component
public class VideoModerationServiceFallback implements VideoModerationService{
    @Override
    public String videoModeration(Long id) {
        System.out.println("降级处理--------------");
        return "自动审核失败";
    }
}

package com.xuecheng.media.service.jobhandler;

import com.xuecheng.media.service.MediaProcessService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 任务处理补偿类：如果有线程抢占了某个视频的处理任务，如果线程处理过程中挂掉了，该视频的状态将会一直是处理中，其它线程将无法处理，这个问题需要用补偿机制。
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/5
 */
@Slf4j
@Component
public class VideoCompensateTask {

    @Autowired
    private MediaProcessService mediaFileProcessService;

    /**
     * 视频处理补偿任务 todo 未经过测试
     */
    @XxlJob("videoCompensateJobHandler")
    public void videoCompensateJobHandler() throws Exception {
        //查询超过执行期限的任务并将其状态更新为“失败”
        mediaFileProcessService.editTimeoutTasks();
    }
}

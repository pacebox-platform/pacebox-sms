package tech.mhuang.pacebox.sms.inteceptor;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tech.mhuang.pacebox.core.chain.BaseChain;
import tech.mhuang.pacebox.core.chain.BaseInterceptor;
import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.util.ObjectUtil;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.json.jackson.JacksonJsonService;
import tech.mhuang.pacebox.sms.BaseSmsHandler;
import tech.mhuang.pacebox.sms.domain.SmsSendRequest;
import tech.mhuang.pacebox.sms.domain.SmsSendResult;

import java.util.Map;

/**
 * 短信发送接口拦截
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface SmsSendInterceptor extends BaseInterceptor<BaseChain<SmsSendRequest, SmsSendResult>, SmsSendResult> {

    /**
     * 默认处理
     *
     * @author mhuang
     * @since 1.0.0
     */
    class Standard implements SmsSendInterceptor {

        private static final Logger log = LoggerFactory.getLogger(Standard.class);
        /**
         * 具体配置了多少个短信处理器(发送时进行指定）
         */
        private final Map<String, BaseSmsHandler> smsHandlerMap;

        private final BaseJsonService jsonConverter = new JacksonJsonService();

        public Standard(Map<String, BaseSmsHandler> smsHandlerMap) {
            this.smsHandlerMap = smsHandlerMap;
        }

        @Override
        public SmsSendResult interceptor(BaseChain<SmsSendRequest, SmsSendResult> chain) {
            SmsSendRequest request = chain.request();
            log.info("开始发送短信====request:{}", jsonConverter.toString(request));
            SmsSendResult result;
            BaseSmsHandler smsHandler = smsHandlerMap.get(request.getType());
            if (ObjectUtil.isEmpty(smsHandler)) {
                result = SmsSendResult.builder().withSuccess(false)
                        .withMessage("找不到发送的短信配置")
                        .withThrowable(new BusinessException(500, "找不到发送的短信配置")).build();
            } else {
                result = smsHandler.send(request);
            }
            log.info("短信发送结果====request:{},response:{}", jsonConverter.toString(request), jsonConverter.toString(result));
            return result;
        }
    }
}
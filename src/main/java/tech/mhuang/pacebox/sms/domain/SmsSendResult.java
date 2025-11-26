package tech.mhuang.pacebox.sms.domain;

import tech.mhuang.pacebox.core.dict.BasicDict;

/**
 * 短信发送的应答类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class SmsSendResult {

    /**
     * 回执ID
     */
    private String bizId;

    /**
     * 请求id
     */
    private String requestId;

    /**
     * 短信真实状态
     */
    private boolean success;

    /**
     * 短信反馈本文
     */
    private String message;

    /**
     * 扩展参数、用于自行业务处理
     */
    private BasicDict extendParam;

    /**
     * 异常
     */
    private Throwable throwable;

    public String getBizId() {
        return bizId;
    }

    public void setBizId(String bizId) {
        this.bizId = bizId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public BasicDict getExtendParam() {
        return extendParam;
    }

    public void setExtendParam(BasicDict extendParam) {
        this.extendParam = extendParam;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public void setThrowable(Throwable throwable) {
        this.throwable = throwable;
    }

    public static SmsSendResultBuilder builder() {
        return new SmsSendResultBuilder();
    }

    public static final class SmsSendResultBuilder {
        private final SmsSendResult smsSendResult;

        private SmsSendResultBuilder() {
            smsSendResult = new SmsSendResult();
        }

        public SmsSendResultBuilder withBizId(String bizId) {
            smsSendResult.setBizId(bizId);
            return this;
        }

        public SmsSendResultBuilder withRequestId(String requestId) {
            smsSendResult.setRequestId(requestId);
            return this;
        }

        public SmsSendResultBuilder withSuccess(boolean success) {
            smsSendResult.setSuccess(success);
            return this;
        }

        public SmsSendResultBuilder withMessage(String message) {
            smsSendResult.setMessage(message);
            return this;
        }

        public SmsSendResultBuilder withExtendParam(BasicDict extendParam) {
            smsSendResult.setExtendParam(extendParam);
            return this;
        }

        public SmsSendResultBuilder withThrowable(Throwable throwable) {
            smsSendResult.setThrowable(throwable);
            return this;
        }

        public SmsSendResult build() {
            return smsSendResult;
        }
    }
}
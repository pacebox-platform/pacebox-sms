package tech.mhuang.pacebox.sms.domain;

import tech.mhuang.pacebox.core.dict.BasicDict;

/**
 * 短信发送工具类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class SmsSendRequest {

    /**
     * 冗余短信key
     */
    String type;

    /**
     * 调用短信得应用id
     */
    String appId;
    /**
     * 手机号
     */
    String mobile;

    /**
     * 消息内容
     */
    String content;

    /**
     * 签名
     */
    String sign;

    /**
     * 替换的模板code
     */
    String templateCode;

    /**
     * 模板参数
     */
    BasicDict templateParam;

    /**
     * 扩展参数、用于自行业务处理(采用回调时会带入)
     */
    BasicDict extendParam;

    /**
     * 回调url。云片短信时存在
     */
    String callBackUrl;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public BasicDict getTemplateParam() {
        return templateParam;
    }

    public void setTemplateParam(BasicDict templateParam) {
        this.templateParam = templateParam;
    }

    public BasicDict getExtendParam() {
        return extendParam;
    }

    public void setExtendParam(BasicDict extendParam) {
        this.extendParam = extendParam;
    }

    public String getCallBackUrl() {
        return callBackUrl;
    }

    public void setCallBackUrl(String callBackUrl) {
        this.callBackUrl = callBackUrl;
    }

    public static SmsSendRequestBuilder builder() {
        return new SmsSendRequestBuilder();
    }


    public static final class SmsSendRequestBuilder {
        private final SmsSendRequest smsSendRequest;

        private SmsSendRequestBuilder() {
            smsSendRequest = new SmsSendRequest();
        }

        public SmsSendRequestBuilder withType(String type) {
            smsSendRequest.setType(type);
            return this;
        }

        public SmsSendRequestBuilder withAppId(String appId) {
            smsSendRequest.setAppId(appId);
            return this;
        }

        public SmsSendRequestBuilder withMobile(String mobile) {
            smsSendRequest.setMobile(mobile);
            return this;
        }

        public SmsSendRequestBuilder withContent(String content) {
            smsSendRequest.setContent(content);
            return this;
        }

        public SmsSendRequestBuilder withSign(String sign) {
            smsSendRequest.setSign(sign);
            return this;
        }

        public SmsSendRequestBuilder withTemplateCode(String templateCode) {
            smsSendRequest.setTemplateCode(templateCode);
            return this;
        }

        public SmsSendRequestBuilder withTemplateParam(BasicDict templateParam) {
            smsSendRequest.setTemplateParam(templateParam);
            return this;
        }

        public SmsSendRequestBuilder withExtendParam(BasicDict extendParam) {
            smsSendRequest.setExtendParam(extendParam);
            return this;
        }

        public SmsSendRequestBuilder withCallBackUrl(String callBackUrl) {
            smsSendRequest.setCallBackUrl(callBackUrl);
            return this;
        }

        public SmsSendRequest build() {
            return smsSendRequest;
        }
    }
}
package tech.mhuang.pacebox.sms;

import lombok.experimental.Tolerate;

/**
 * 短信字段属性
 *
 * @author mhuang
 * @since 1.0.0
 */

public class SmsFieldProperties {

    @Tolerate
    public SmsFieldProperties() {

    }

    /**
     * 短信驱动
     */
    private Class<? extends BaseSmsHandler> driver;

    /**
     * 区域
     */
    private String region;

    /**
     * accessKey
     */
    private String accessKey;

    /**
     * accessSecret
     */
    private String accessSecret;

    /**
     * 是否使用代理
     */
    private boolean useProxy;

    /**
     * 代理主机
     */
    private String proxyHost;

    /**
     * 代理端口
     */
    private int proxyPort;

    public Class<? extends BaseSmsHandler> getDriver() {
        return driver;
    }

    public void setDriver(Class<? extends BaseSmsHandler> driver) {
        this.driver = driver;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getAccessSecret() {
        return accessSecret;
    }

    public void setAccessSecret(String accessSecret) {
        this.accessSecret = accessSecret;
    }

    public boolean isUseProxy() {
        return useProxy;
    }

    public void setUseProxy(boolean useProxy) {
        this.useProxy = useProxy;
    }

    public String getProxyHost() {
        return proxyHost;
    }

    public void setProxyHost(String proxyHost) {
        this.proxyHost = proxyHost;
    }

    public int getProxyPort() {
        return proxyPort;
    }

    public void setProxyPort(int proxyPort) {
        this.proxyPort = proxyPort;
    }

    public static SmsFieldPropertiesBuilder builder() {
        return new SmsFieldPropertiesBuilder();
    }


    public static final class SmsFieldPropertiesBuilder {
        private SmsFieldProperties smsFieldProperties;

        private SmsFieldPropertiesBuilder() {
            smsFieldProperties = new SmsFieldProperties();
        }


        public SmsFieldPropertiesBuilder withDriver(Class<? extends BaseSmsHandler> driver) {
            smsFieldProperties.setDriver(driver);
            return this;
        }

        public SmsFieldPropertiesBuilder withRegion(String region) {
            smsFieldProperties.setRegion(region);
            return this;
        }

        public SmsFieldPropertiesBuilder withAccessKey(String accessKey) {
            smsFieldProperties.setAccessKey(accessKey);
            return this;
        }

        public SmsFieldPropertiesBuilder withAccessSecret(String accessSecret) {
            smsFieldProperties.setAccessSecret(accessSecret);
            return this;
        }

        public SmsFieldPropertiesBuilder withUseProxy(boolean useProxy) {
            smsFieldProperties.setUseProxy(useProxy);
            return this;
        }

        public SmsFieldPropertiesBuilder withProxyHost(String proxyHost) {
            smsFieldProperties.setProxyHost(proxyHost);
            return this;
        }

        public SmsFieldPropertiesBuilder withProxyPort(int proxyPort) {
            smsFieldProperties.setProxyPort(proxyPort);
            return this;
        }

        public SmsFieldProperties build() {
            return smsFieldProperties;
        }
    }
}

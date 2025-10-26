package com.cl.config;

import java.io.FileWriter;
import java.io.IOException;

/* *
 *类名：AlipayConfig
 *功能：基础配置类
 *详细：设置帐户有关信息及返回路径
 *修改日期：2017-04-05
 *说明：
 *以下代码只是为了方便商户测试而提供的样例代码，商户可以根据自己网站的需要，按照技术文档编写,并非一定要使用该代码。
 *该代码仅供学习和研究支付宝接口使用，只是提供一个参考。
 */

public class AlipayConfig {
//↓↓↓↓↓↓↓↓↓↓请在这里配置您的基本信息↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓
	// 应用ID,您的APPID，收款账号既是您的APPID对应支付宝账号
	public static String app_id = "2021000118647840";
	
	// 商户私钥，您的PKCS8格式RSA2私钥
    public static String merchant_private_key = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCM4fq/WmWSBapCBSgdL02cGKvZ6oMMF6YOwgTjWUOPxMW5RKG6XGWkfYPCxxjD3MkVkxRKpl29vrfpueOvQXXuhF6y6PYoCujmDLVEb/QMujjzIpI3Jv1FutKbZu4F6CgYYUOC+fQqYLC6bn7f+OhcKs4SbFBgNPJPm2kYnvKDtim+A8p8OnvZrJSiZEVD2xwBInPUecwSE2wEVWUDsn7rMg1xjvCEM7JoCo//F7nafaaDnmNcS/xf/z1875EhmE0bVJpZEZ9/ue92BGIGFcRE1i5lncsIKhjdS5KO5Xlr/vW4G6Q+2U8A2WHMb/wtEMe6e9CJMozQqk4rm/0/vu51AgMBAAECggEAB1stWpx/vTYqg7P9OjjkFoh7QK+sFA+QDik3VB+vFWyy3k+lGjQE4qfjH2KB+ogmv8ekQZmaP3Qb6kpYhygl3kRvJWxgngqjyo9TT7WAysFWg+uEMvkINIHiyVaAizJqFYvOmKIwi53s3G80lMFMcLOTewbI050wIdP9ktmJ1DK0nXa+6P2ondgUD7yr+XnGPiLczS+9ZRGJ4PGwFO0skVTp5KLz72Lwpimd8AhLxY6wKUhwitmzppLDWRfmYy93oBdGgGax0cxlEmxl2awZcA0VmjquFpGdWeqJVwHyQP4i+3fp+n0He6y3imJHdtuJ2unEsMmjeNNnIgPOmwX+6QKBgQDl06BoImtLJ8e3Kl2O89/0jKFyKt/cP0Ir35juoLcM4YUATBocYjPPARtf9Y3obSfnAUvFVZpjSYRAUmcId0RvSq52c4IlGmxGEVMGkNMkTY4JEqjZQGtRC3ybxzfBVNI9rwwhUQtb0mv+ywvWt3Me77cg7YkdLnFV3yNmYT6vRwKBgQCc7UdgkziNWNFr68b+3f1FFikb/fJRnVVLVDK8NpnICBGncDQAGIIOHGdTOWY5H/Jr36QGELM00l9Qqjct6hOeaL7IgMbSL5Le5WffkT4z7dES+N1H3jXiVmFZHVCPn3MKzgsQcH9Ae3d4UZnfDY4LqDv2fIQpRwnXuZ+YAQSqYwKBgEkAZLZPIIeZ1i1PLrKmsl+KgAm0prDeAxXOi1RZBmv4AngqtCyJ4O0C7AAaDn5ilcchuUCwRT7+bhzET+f3gmxba3lCjXddokDLZfTy8a5ZWCF3pNyFQtFWdblBmWs2lyVywcafaJ09BILFWjhUwyNzf1bdPK1hQCzHmQX/I5snAoGBAIzDnyo3BRxtVnWLKpaGRGDLbxbH5axmCBOpNFV2WN2At21NjaekVE0aF2kk7NhDGu6+zmAObOHt70fpV9Pcy7pl1PT/5ti1ifZdK570pypnogp1p/CGmCkuOOZ6EEC007oWdwBJGSybU+BeujrF6uvz/c2thdONAHw86rar+yZnAoGBAKnKOtL3AZeRqW8qQ9y3DqiIaY1v3JIy5/zT1v5p6STPRfzmbgd4p1BRPUkUt4ZkbxzcVb2rV5IsILcnxpADas1zMuw8rUhK7uO7SY84gimP4G/tE4RACfuszMEU7BzlY5j6sf41JQ6UwfNFAiyFVBOgWM33IPSsgYUE768lSDIl";
	
	// 支付宝公钥,查看地址：https://openhome.alipay.com/platform/keyManage.htm 对应APPID下的支付宝公钥。
    public static String alipay_public_key = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnUxtJXDu8rXECXymjb1lHjA8F1cykn4EcTlB15LwW9mMEJ+j5uBQoAGGyq47Lg7NCDA0rsJribru1P/0BrLqcQqpGFjTPfV6SRPvKCyNk8CQWfOMaeksYz9/EHhR23b2SugpKaNP+p0wbYjd1uCSlYUouBog1dnyysTDsAXKBeTyzdJt/m7K8Bi5s4rh34kOdmwdSaYKHOpVzmjf5mq69GJBn9/H0Aozs4aIX0CXQRE314d0JtQTtrnetigjSQwjP1FDZ2pAWmcJmdggs2koquDzq3vW/TCLXLAPlW4xYLGLEB2kS8NxHA00jvNeK7bWp4D3In7BqRQiLiy30RJ3kwIDAQAB";

    // 服务器异步通知页面路径  需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
    public static String notify_url = "http://localhost:8080/cl3877167/";

    // 页面跳转同步通知页面路径 需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
    public static String return_url = "http://localhost:8080/cl3877167/manage/index.html#/";

	// 签名方式
	public static String sign_type = "RSA2";
	
	// 字符编码格式
	public static String charset = "utf-8";
	
	// 支付宝网关
	public static String gatewayUrl = "https://openapi.alipaydev.com/gateway.do";
	
	// 支付宝网关
	public static String log_path = "C:\\";


//↑↑↑↑↑↑↑↑↑↑请在这里配置您的基本信息↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑

    /** 
     * 写日志，方便测试（看网站需求，也可以改成把记录存入数据库）
     * @param sWord 要写入日志里的文本内容
     */
    public static void logResult(String sWord) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(log_path + "alipay_log_" + System.currentTimeMillis()+".txt");
            writer.write(sWord);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}


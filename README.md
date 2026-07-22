# Imperium
Imperium 是一个轻量级、零依赖的 Java 工具库，专注于提供简洁易用的日志记录和 HTTP 请求功能，旨在减少样板代码，提升开发效率。

## 导入Imperium

### Maven
```XML
<dependency>
    <groupId>io.github.fascesaedi</groupId>
    <artifactId>imperium</artifactId>
    <version>1.0.0</version>
</dependency>
```

## 使用日志

### 导入日志

使用以下代码导入日志工具：

```Java
import xyz.imperium.log.Log;
```

### 使用日志
以下是Log的所有方法：
```Java
Log.error(String log);
Log.info(String log);
Log.debug(String log);
Log.warn(String log);
Log.norm(String log);
Log.success(String log);
```

## 使用Http

### 导入Http

使用以下代码导入Http工具：

```Java
import xyz.imperium.net.Http;
```

### 使用Http
以下是Http所有方法：
```Java
Http.get(String url);
Http.get(String url, int timeout);
Http.post(String url, String jsonBody);
Http.post(String url, String jsonBody, int timeout);
Http.post(String url, String jsonBody, int timeout, String... headers);
```

>url - 请求地址

>timeout - 超时时间

> jsonBody - 请求体

> headers - 请求头

## 使用示例

```Java
// 日志使用示例
Log.info("应用启动成功");
Log.error("连接数据库失败", exception);

// HTTP 使用示例
String response = Http.get("https://api.example.com/data", 5000);
Http.post("https://api.example.com/submit", "{\"key\":\"value\"}", 5000, "Content-Type: application/json");
```

## LICENSE
本项目使用[Apache 2.0](http://www.apache.org/licenses/)作为开源许可证
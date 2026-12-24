package com.ezakat;
import org.apache.catalina.startup.Tomcat;
import java.io.File;
import java.nio.file.*;
public class Main {
 public static void main(String[] args) throws Exception {
  DB.init();
  // Deploy a clean copy of the JSP application with JSTL in WEB-INF/lib.
  Path source=Path.of("src/main/webapp"), dest=Path.of("target/webapp");
  try(var files=Files.walk(source)) { for(Path p:files.toList()) {
   Path out=dest.resolve(source.relativize(p));
   if(Files.isDirectory(p)) Files.createDirectories(out);
   else Files.copy(p,out,StandardCopyOption.REPLACE_EXISTING);
  }}
  Path lib=dest.resolve("WEB-INF/lib"); Files.createDirectories(lib);
  try(var jars=Files.newDirectoryStream(Path.of("target/dependency"),"jakarta.servlet.jsp.jstl*.jar")) {
   for(Path jar:jars) Files.copy(jar,lib.resolve(jar.getFileName()),StandardCopyOption.REPLACE_EXISTING);
  }
  Tomcat t=new Tomcat(); t.setBaseDir(new File("target/tomcat").getAbsolutePath()); t.setPort(8080); t.getConnector().setProperty("address","127.0.0.1");
  var c=t.addWebapp("/ezakat",dest.toAbsolutePath().toString());
  c.setParentClassLoader(Main.class.getClassLoader());
  Tomcat.addServlet(c,"app",new App()); c.addServletMappingDecoded("/app","app");
  t.start(); System.out.println("E-ZAKAT: http://localhost:8080/ezakat/app"); t.getServer().await();
 }
}

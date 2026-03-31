package com.company.competitions;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.lang.String;
import java.net.URLEncoder;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import com.company.competitions.app.GetEmployersFromDep;
import com.company.competitions.app.GreedySolutionBean;
import com.company.competitions.entity.Document;
import com.company.competitions.entity.Employee;
import com.company.competitions.entity.User;
import com.nimbusds.jose.util.Resource;
import io.jmix.core.DataManager;
import io.jmix.core.FileRef;
import io.jmix.core.FileStorage;
import io.jmix.core.ReferenceToEntitySupport;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.core.security.SecurityContextHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.embedded.UndertowWebServerFactoryCustomizer;
import org.springframework.boot.web.embedded.undertow.UndertowReactiveWebServerFactory;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
//
@RestController
@RequestMapping("/rest/service")
public class RestApi {

    private final ReferenceToEntitySupport referenceToEntitySupport;

    @GetMapping("/sample")
    public String sample() {
        System.out.println("easy");
        return "Sample";
    }
//
//
//
//    public static class DepartmentRequest {
//        public String department;
//        public String longName;
//        public String shortName;
//
//        public String getDepartment() {
//            return department;
//        }
//
//        public void setDepartment(String department) {
//            this.department = department;
//        }
//
//        public String getLongName() {
//            return longName;
//        }
//
//        public void setLongName(String longName) {
//            this.longName = longName;
//        }
//
//        public String getShortName() {
//            return shortName;
//        }
//
//        public void setShortName(String shortName) {
//            this.shortName = shortName;
//        }
//    }
//

    private final CurrentAuthentication currentAuthentication;

    public RestApi(CurrentAuthentication currentAuthentication, DataManager dataManager, FileStorage fileStorage, ReferenceToEntitySupport referenceToEntitySupport) {
        this.currentAuthentication = currentAuthentication;
        this.dataManager = dataManager;
        this.fileStorage = fileStorage;
        this.referenceToEntitySupport = referenceToEntitySupport;
    }

    private final DataManager dataManager;

    private final FileStorage fileStorage;

    ////    @PostMapping("/uploadFile")
////    public String uploadFile(@RequestParam("userId") UUID userId,
////                             @RequestParam("file") MultipartFile file) {
////
////        User user = dataManager.load(User.class).id(userId).optional().orElseThrow();
////
////        Document userFile = dataManager.create(Document.class);
////       // userFile.setEmployee(user);
////        userFile.setName(file.getOriginalFilename());
////
////        //userFile.setContentType(file.getContentType());
////        try {
////            userFile.setContent(file.getBytes());
////        } catch(IOException e) {
////            throw new RuntimeException("Ошибка при чтении файла", e);
////        }
////        userFile.setCreatedDate(java.time.OffsetDateTime.now());
////
////        dataManager.save(userFile);
////
////        return "Файл успешно сохранен";
////    }

    public class FileResponse {
        private String filePath;
        private String fileName;

        public FileResponse(String filePath, String fileName) {
            this.filePath = filePath;
            this.fileName = fileName;
        }
        public String getFilePath() {
            return filePath;
        }

        public void setFilePath(String filePath) {
            this.filePath = filePath;
        }

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

    }
    @PostMapping("/upload")
    public Document upload(@RequestPart("file") MultipartFile file,
                                            @RequestPart("title") String title) throws IOException {

        UUID currentUserId = ((User) currentAuthentication.getUser()).getId();
        System.out.println(" not easy");
        String filename = file.getOriginalFilename();
        FileRef fileRef = fileStorage.saveStream(filename, file.getInputStream());

        // Создаем новые сущности
        Document document = dataManager.create(Document.class);
        document.setName(title);
        document.setFile(fileRef);
        User owner = dataManager.load(User.class).id(currentUserId).one();
        document.setUser(owner);

        dataManager.save(document);
        System.out.println(document);
       // return new FileResponse(document.getFile().getPath(), filename);
       return document;
    }

    @GetMapping("/allDocs")
    public List<Document> allDocs() {
        List<Document> userDocuments = dataManager.load(Document.class)
                .query("select e from comp_Document e where e.user =:user")
                .parameter("user", ((User) currentAuthentication.getUser())).list();
        return userDocuments;
    }



}
package com.example.start16.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class UploadController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    // 기본 iframe 방식 업로드
    @GetMapping("/upload")
    public String uploadPage() {
        return "1_upload";
    }

    @PostMapping("/upload")
    @ResponseBody
    public String handleFileUpload(@RequestParam("file") MultipartFile file) {
        if (!file.isEmpty()) {
            try {
                saveFile(file);
                return "<script>parent.addFilePath('File uploaded successfully: " + file.getOriginalFilename() + "');</script>";
            } catch (IOException e) {
                e.printStackTrace();
                return "<script>parent.addFilePath('Upload failed: " + e.getMessage() + "');</script>";
            }
        } else {
            return "<script>parent.addFilePath('File is empty');</script>";
        }
    }

    private void saveFile(MultipartFile file) throws IOException {
//        String fileName = file.getOriginalFilename();
//        File dest = new File(uploadDir + fileName);
//        dest.getParentFile().mkdirs();
//        file.transferTo(dest);

        String fileName = file.getOriginalFilename();
        File dest = new File(uploadDir, fileName);

        File parentDir = dest.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        file.transferTo(dest);
    }

    // Step 1: 여러 input 태그 예제 페이지
    @GetMapping("/upload/ajax/step1")
    public String uploadAjaxStep1() {
        return "2_upload_ajax_1";
    }

    // Step 2: multiple 속성 예제 페이지
    @GetMapping("/upload/ajax/step2")
    public String uploadAjaxStep2() {
        return "3_upload_ajax_2";
    }

    // Step 3: Drag & Drop 예제 페이지
    @GetMapping("/upload/ajax/step3")
    public String uploadAjaxStep3() {
        return "4_upload_ajax_3";
    }

    // Step 4: Drag & Drop (Multiple) 예제 페이지
    @GetMapping("/upload/ajax/step4")
    public String uploadAjaxStep4() {
        return "5_upload_ajax_4";
    }

    // Step 5: Download 예제 페이지
    @GetMapping("/upload/ajax/step5")
    public String uploadAjaxStep5() {
        return "6_upload_ajax_5";
    }

    // Step 1 처리: 여러 input 태그 (file1, file2)
    @PostMapping("/upload/ajax/multi-input")
    @ResponseBody
    public String handleAjaxMultiInput(@RequestParam("file1") MultipartFile file1,
                                       @RequestParam("file2") MultipartFile file2) {
        try {
            if (!file1.isEmpty()) saveFile(file1);
            if (!file2.isEmpty()) saveFile(file2);
            return "Step 1 Upload Success";
        } catch (IOException e) {
            e.printStackTrace();
            return "Step 1 Upload Failed: " + e.getMessage();
        }
    }

    // Step 2 처리: 하나의 input 태그에 multiple 속성
    @PostMapping("/upload/ajax/multiple")
    @ResponseBody
    public String handleAjaxMultiple(@RequestParam("files") List<MultipartFile> files) {
        try {
            for (MultipartFile file : files) {
                if (!file.isEmpty()) {
                    saveFile(file);
                }
            }
            return "Step 2 Upload Success (" + files.size() + " files)";
        } catch (IOException e) {
            e.printStackTrace();
            return "Step 2 Upload Failed: " + e.getMessage();
        }
    }

    // Step 3 처리: Drag & Drop 업로드 (단일 파일)
    @PostMapping("/upload/ajax/drag-drop")
    @ResponseBody
    public String handleDragDropUpload(@RequestParam("file") MultipartFile file) {
        try {
            return saveFileWithUUID(file);
        } catch (IOException e) {
            e.printStackTrace();
            return "Upload Failed";
        }
    }

    // Step 4 처리: Drag & Drop 업로드 (다중 파일)
    @PostMapping("/upload/ajax/drag-drop-multiple")
    @ResponseBody
    public List<String> handleDragDropMultipleUpload(@RequestParam("files") List<MultipartFile> files) {
        List<String> uploadedFiles = new ArrayList<>();
        try {
            for (MultipartFile file : files) {
                if (!file.isEmpty()) {
                    uploadedFiles.add(saveFileWithUUID(file));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return uploadedFiles;
    }

    // 파일 표시 (이미지 또는 다운로드)
    @GetMapping("/displayFile")
    public ResponseEntity<Resource> displayFile(@RequestParam("fileName") String fileName) {
        Resource resource = new FileSystemResource(uploadDir + fileName);
        if (!resource.exists()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        HttpHeaders header = new HttpHeaders();
        Path path = Paths.get(uploadDir + fileName);
        try {
            header.add("Content-Type", Files.probeContentType(path));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(resource, header, HttpStatus.OK);
    }

    private String saveFileWithUUID(MultipartFile file) throws IOException {
        String originalName = file.getOriginalFilename();
        String uuid = UUID.randomUUID().toString();
        String savedName = uuid + "_" + originalName;

//        File dest = new File(uploadDir + savedName);
//        dest.getParentFile().mkdirs();
//        file.transferTo(dest);
//        return savedName;
//        file.transferTo(dest);

        File dest = new File(uploadDir, savedName);
        File parentDir = dest.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        file.transferTo(dest);
        return savedName;

    }

    // 파일 삭제
    @PostMapping("/deleteFile")
    @ResponseBody
    public String deleteFile(@RequestParam("fileName") String fileName) {
        File file = new File(uploadDir + fileName);
        if (file.exists()) {
            if (file.delete()) {
                return "deleted";
            }
        }
        return "failed";
    }

    // 파일 다운로드
    @GetMapping("/downloadFile")
    public ResponseEntity<Resource> downloadFile(@RequestParam("fileName") String fileName) {
        Resource resource = new FileSystemResource(uploadDir + fileName);
        if (!resource.exists()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        // 원본 파일명 추출 (UUID 제거)
        String originalName = fileName.substring(fileName.indexOf("_") + 1);

        HttpHeaders header = new HttpHeaders();
        header.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + originalName + "\"");
        header.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE);

        return new ResponseEntity<>(resource, header, HttpStatus.OK);
    }
}

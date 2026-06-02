package com.example.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@MultipartConfig
public class FileServlet extends HttpServlet {
	
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final String UPLOAD_DIR = "uploads";
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) dir.mkdir();
        String fileName = req.getParameter("file");


        if (fileName != null) {
            File file = new File(dir, fileName);
            res.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            FileInputStream in = new FileInputStream(file);
            OutputStream out = res.getOutputStream();

            in.transferTo(out);
            in.close();
            return;
        }

        PrintWriter out = res.getWriter();
        res.setContentType("text/html");
        out.println("<h2>Uploaded Files</h2>");

        for (File f : dir.listFiles()) {
            out.println("<a href='files?file=" + f.getName() + "'>" + f.getName() + "</a><br>");
        }

        out.println("<br><a href='index.html'>Back</a>");
    }

    
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) dir.mkdir();

        Part filePart = req.getPart("file");
        String fileName = filePart.getSubmittedFileName();

        filePart.write(UPLOAD_DIR + "/" + fileName);

        res.sendRedirect("files");
    }
}

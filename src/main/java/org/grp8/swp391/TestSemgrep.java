package org.grp8.swp391;

import org.springframework.web.bind.annotation.CrossOrigin;

public class TestSemgrep {
    @CrossOrigin("*")
    public void openCors() {
        System.out.println("hello");
    }


    @CrossOrigin("http://example.com")
    public void safeCors() {
        System.out.println("hello");
    }
}

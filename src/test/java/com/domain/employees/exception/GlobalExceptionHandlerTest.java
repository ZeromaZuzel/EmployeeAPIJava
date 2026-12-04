package com.domain.employees.exception;

import com.domain.employees.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = GlobalExceptionHandlerTest.TestController.class)
@Import({GlobalExceptionHandlerTest.TestController.class, SecurityConfig.class})
@WithMockUser
public class GlobalExceptionHandlerTest {

    @RestController
    @Validated
    static class TestController {
        record TestRequest(@NotBlank String name, @Size(max = 5) String code) {
        }

        @GetMapping("/test/employees/{id}")
        String findEmployee(@PathVariable Long id) {
            throw new EmployeeNotFoundException(id);
        }

        @PostMapping("/test/employees")
        String createEmployee(@Valid @RequestBody TestRequest request) {
            return "created";
        }

        @GetMapping("/test/search")
        String search(@RequestParam @Size(min = 2) String name) {
            return "found";
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Test
    void employeNotFoundReturns404() throws Exception {
        mockMvc.perform(get("/test/employees/5"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Employee with id 5 not found."))
                .andExpect(jsonPath("$.path").value("/test/employees/5"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.fieldErrors").doesNotExist());
    }

    @Test
    void idThatIsNotNumberReturns400() throws Exception {
        mockMvc.perform(get("/test/employees/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Bad Request"))
                .andExpect(content().string(not(containsString("NumberFormatException"))));
    }

    @Test
    void missingRequestParamReturns400() throws Exception {
        mockMvc.perform(get("/test/search"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}


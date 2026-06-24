package com.bfhl;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // ── Helper ────────────────────────────────────────────────────────────

    private BfhlResponse callApi(List<String> data) throws Exception {
        BfhlRequest req = new BfhlRequest(data);
        MvcResult result = mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn();

        return objectMapper.readValue(result.getResponse().getContentAsString(), BfhlResponse.class);
    }

    // ── Example A ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example A: mixed input with numbers, letters and special char")
    void testExampleA() throws Exception {
        BfhlResponse res = callApi(Arrays.asList("a", "1", "334", "4", "R", "$"));

        assertThat(res.isSuccess()).isTrue();
        assertThat(res.getOddNumbers()).containsExactly("1");
        assertThat(res.getEvenNumbers()).containsExactlyInAnyOrder("334", "4");
        assertThat(res.getAlphabets()).containsExactlyInAnyOrder("A", "R");
        assertThat(res.getSpecialCharacters()).containsExactly("$");
        assertThat(res.getSum()).isEqualTo("339");
        assertThat(res.getConcatString()).isEqualTo("Ra");
    }

    // ── Example B ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example B: multiple numbers, alphabets and special chars")
    void testExampleB() throws Exception {
        BfhlResponse res = callApi(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        assertThat(res.isSuccess()).isTrue();
        assertThat(res.getOddNumbers()).containsExactly("5");
        assertThat(res.getEvenNumbers()).containsExactlyInAnyOrder("2", "4", "92");
        assertThat(res.getAlphabets()).containsExactlyInAnyOrder("A", "Y", "B");
        assertThat(res.getSpecialCharacters()).containsExactlyInAnyOrder("&", "-", "*");
        assertThat(res.getSum()).isEqualTo("103");
        assertThat(res.getConcatString()).isEqualTo("ByA");
    }

    // ── Example C ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example C: multi-character alphabetic tokens only")
    void testExampleC() throws Exception {
        BfhlResponse res = callApi(Arrays.asList("A", "ABCD", "DOE"));

        assertThat(res.isSuccess()).isTrue();
        assertThat(res.getOddNumbers()).isEmpty();
        assertThat(res.getEvenNumbers()).isEmpty();
        assertThat(res.getAlphabets()).containsExactly("A", "ABCD", "DOE");
        assertThat(res.getSpecialCharacters()).isEmpty();
        assertThat(res.getSum()).isEqualTo("0");
        assertThat(res.getConcatString()).isEqualTo("EoDdCbAa");
    }

    // ── Edge cases ────────────────────────────────────────────────────────

    @Test
    @DisplayName("Empty data array returns zeroed/empty response")
    void testEmptyArray() throws Exception {
        BfhlResponse res = callApi(List.of());

        assertThat(res.isSuccess()).isTrue();
        assertThat(res.getOddNumbers()).isEmpty();
        assertThat(res.getEvenNumbers()).isEmpty();
        assertThat(res.getAlphabets()).isEmpty();
        assertThat(res.getSpecialCharacters()).isEmpty();
        assertThat(res.getSum()).isEqualTo("0");
        assertThat(res.getConcatString()).isEmpty();
    }

    @Test
    @DisplayName("Response always contains user_id, email, roll_number")
    void testResponseMetadata() throws Exception {
        BfhlResponse res = callApi(List.of("1"));

        assertThat(res.getUserId()).isNotBlank();
        assertThat(res.getEmail()).isNotBlank();
        assertThat(res.getRollNumber()).isNotBlank();
    }

    @Test
    @DisplayName("Numbers in response must be strings (not raw integers)")
    void testNumbersAreStrings() throws Exception {
        // Verify by inspecting raw JSON – numbers must appear quoted
        BfhlRequest req = new BfhlRequest(Arrays.asList("7", "8"));
        MvcResult result = mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andReturn();

        String json = result.getResponse().getContentAsString();
        // "sum" value should be a JSON string, e.g. "sum":"15" not "sum":15
        assertThat(json).contains("\"sum\":\"15\"");
    }

    @Test
    @DisplayName("Missing body returns 400 bad request")
    void testMissingBody() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Malformed JSON returns 400 bad request")
    void testMalformedJson() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("not-json"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Sum of only even numbers is correct")
    void testSumEvenOnly() throws Exception {
        BfhlResponse res = callApi(Arrays.asList("2", "4", "6"));
        assertThat(res.getSum()).isEqualTo("12");
        assertThat(res.getOddNumbers()).isEmpty();
    }

    @Test
    @DisplayName("Alphabets are always returned in uppercase")
    void testAlphabetsUppercase() throws Exception {
        BfhlResponse res = callApi(Arrays.asList("abc", "xyz"));
        assertThat(res.getAlphabets()).containsExactly("ABC", "XYZ");
    }
}

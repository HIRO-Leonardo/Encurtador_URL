package com.encurtadorlink.V1.service;

import com.encurtadorlink.V1.Service.UrlService;
import com.encurtadorlink.V1.dto.ShortenUrlRequest;
import com.encurtadorlink.V1.entity.UrlEntity;
import com.encurtadorlink.V1.repository.UrlRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
@ExtendWith(MockitoExtension.class)
public class UrlServiceTest {

    @Mock
    private UrlRepository urlRepository;

    @Mock
    private UrlService urlService;

    @Mock
    private UrlEntity urlEntityTest1;

    @Mock
    private UrlEntity urlEntityTest2;

    @Mock
    private UrlEntity urlEntityTest3;

    @Mock
    private MongoTemplate mongoTemplate;

    @BeforeEach
    void setup(){
        urlService = new UrlService(urlRepository,mongoTemplate);

        urlEntityTest1 = new UrlEntity("ed2edd2","www.google.com", Instant.now());
    }


    @Test
    void deveRetornarUrl(){
        Mockito.when(urlRepository.findById("ed2edd2")).thenReturn(Optional.of(urlEntityTest1));

        var result = urlService.redirect("ed2edd2");

        Assertions.assertNotNull(result);
        Assertions.assertEquals("www.google.com", result.getLocation().toString());

    }

    @Test
    void deveRetornarRedirect(){
        var request = new ShortenUrlRequest("https://google.com");
        var servletRequest = new MockHttpServletRequest("POST", "/shorten-url");

        var result = urlService.retornarUrl(request, servletRequest);

        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.startsWith("http://localhost/"));
    }
}

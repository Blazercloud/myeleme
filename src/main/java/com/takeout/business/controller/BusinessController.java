package com.takeout.business.controller;

import com.takeout.business.pojo.Business;
import com.takeout.business.service.BusinessService;
import com.takeout.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/business")
public class BusinessController {

    @Autowired
    private BusinessService businessService;
}
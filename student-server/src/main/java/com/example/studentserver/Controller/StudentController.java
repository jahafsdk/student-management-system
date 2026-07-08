package com.example.studentserver.Controller;

import com.example.studentserver.common.Result;
import com.example.studentserver.entity.Student;
import com.example.studentserver.mapper.StudentMapper;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Resource
    StudentMapper studentMapper;

    @GetMapping("/list")
    public Result<List<Student>> list(){
        List<Student> list = studentMapper.selectAll();
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody Student s){
        studentMapper.insert(s);
        return Result.success("新增成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> del(@PathVariable Integer id){
        studentMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
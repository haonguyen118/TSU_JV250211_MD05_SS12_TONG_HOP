package ra.com.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.com.models.dto.request.FoodDto;
import ra.com.models.dto.response.FoodDataResponse;
import ra.com.models.dto.response.ResponseWrapper;
import ra.com.models.entity.Food;
import ra.com.services.IFoodService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/foods")
public class FoodController {

    private final IFoodService foodService;

    @GetMapping
    public ResponseEntity<?> getAllFoods(@RequestParam(defaultValue = "") String searchName,@PageableDefault(size = 10, page = 0) Pageable pageable) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(foodService.findAll(searchName,pageable))
                        .httpStatus(HttpStatus.OK)
                        .code(200)
                        .build()
        );
    }

    @PostMapping

    public ResponseEntity<?> addFood( @Valid @RequestBody FoodDto foodDto) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(foodService.addFood(foodDto))
                        .httpStatus(HttpStatus.CREATED)
                        .code(201)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateFood( @Valid @RequestBody FoodDto foodDto, @PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(foodService.updateFood(foodDto, id))
                        .httpStatus(HttpStatus.OK)
                        .code(200)
                        .build()
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFood(@PathVariable Long id) {
        foodService.deleteFood(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .httpStatus(HttpStatus.NO_CONTENT)
                        .data("Xóa thành công!")
                        .build()
        );
    }
}

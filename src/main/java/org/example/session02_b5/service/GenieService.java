package org.example.session02_b5.service;

import org.example.session02_b5.model.WishHistory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class GenieService {
    private int wishesLeft = 3;
    private final List<WishHistory> history = new ArrayList<>();
    private void checkWishAvailable() {
        if (wishesLeft <= 0) {
            throw new RuntimeException("Bạn đã hết điều ước!");
        }
    }
    public String wish1(String wish) {
        checkWishAvailable();
        wishesLeft--;
        history.add(new WishHistory(wish, "THÀNH CÔNG", "Tạo điều ước"));
        return "Điều ước 1 đã được thực hiện!";
    }
    public String wish2(String wish) {
        checkWishAvailable();
        wishesLeft--;
        history.add(new WishHistory(wish, "THÀNH CÔNG", "Cập nhật điều ước"));
        return "Điều ước 2 đã được thực hiện";
    }
    public String wish3() {
        checkWishAvailable();
        wishesLeft--;

        String[] results = {"Vàng", "Lâu đài", "Thảm bay"};
        String reward = results[new Random().nextInt(results.length)];

        history.add(new WishHistory("Điều ước ngẫu nhiên", "THÀNH CÔNG", reward));
        return "Bạn nhận được: " + reward;
    }
    public List<WishHistory> getHistory() {
        return history;
    }
    public int getWishesLeft() {
        return wishesLeft;
    }
}
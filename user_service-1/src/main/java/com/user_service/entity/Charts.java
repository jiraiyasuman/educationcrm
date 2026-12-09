package com.user_service.entity;

import java.util.List;

public record Charts(List<ChartPoint> daily, List<ChartPoint> courses, List<ChartPoint> amounts) {

}

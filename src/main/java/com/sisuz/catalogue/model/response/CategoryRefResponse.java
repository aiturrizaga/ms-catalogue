package com.sisuz.catalogue.model.response;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRefResponse {
    private UUID id;
    private String name;
}

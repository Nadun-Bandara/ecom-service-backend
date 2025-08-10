package edu.icet.ecom.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AdminDto {

    private Long id;
    private String name;
    private String email;
    private String role;
    private String password;
}

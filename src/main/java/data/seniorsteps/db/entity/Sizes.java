package data.seniorsteps.db.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Sizes {
    private Integer id;
    @NonNull
    private String name;

}

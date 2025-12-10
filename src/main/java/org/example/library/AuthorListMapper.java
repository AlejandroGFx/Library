package org.example.library;

import java.util.ArrayList;
import java.util.List;

public class AuthorListMapper {

    public static List<AuthorDetailDTO> authorListToAuthorDetailDTOList(List<Author> authorList) {
        List<AuthorDetailDTO> authorDetailDTOList = new ArrayList<>();
        for (Author author : authorList) {
            AuthorDetailDTO authorDetailDTO = AuthorMapper.authorToAuthorDetailDTO(author);
            authorDetailDTOList.add(authorDetailDTO);
        }
        return authorDetailDTOList;
    }
}

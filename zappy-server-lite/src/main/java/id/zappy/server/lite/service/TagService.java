package id.zappy.server.lite.service;

import id.zappy.server.lite.model.request.TagRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.TagResponse;

/**
 * The interface Tag service.
 */
public interface TagService {

    /**
     * Find all base list response.
     *
     * @return the base list response
     */
    BaseListResponse<TagResponse> findAll();

    /**
     * Find by id base value response.
     *
     * @param id the id
     * @return the base value response
     */
    BaseValueResponse<TagResponse> findById(Integer id);

    /**
     * Update base value response.
     *
     * @param id  the id
     * @param tag the tag
     * @return the base value response
     */
    BaseValueResponse<TagResponse> update(Integer id, TagRequest tag);

    /**
     * Save base value response.
     *
     * @param tag the tag
     * @return the base value response
     */
    BaseValueResponse<TagResponse> save(TagRequest tag);

    /**
     * Delete by id base response.
     *
     * @param id the id
     * @return the base response
     */
    BaseResponse deleteById(Integer id);

}

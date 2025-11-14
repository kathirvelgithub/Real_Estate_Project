package com.example.Property_Service.repository;

import com.example.Property_Service.entity.Property;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long>, JpaSpecificationExecutor<Property> {

    /**
     * Find all properties by location
     */
    List<Property> findByLocation(String location);

    /**
     * Find all properties by property type
     */
    List<Property> findByPropertyType(String propertyType);

    /**
     * Find all properties by city
     */
    List<Property> findByCity(String city);

    /**
     * Find properties by owner ID
     */
    List<Property> findByOwnerId(Long ownerId);

    /**
     * Find available properties
     */
    Page<Property> findByAvailableTrue(Pageable pageable);

    /**
     * Find featured properties
     */
    List<Property> findByFeaturedTrueOrderByCreatedAtDesc();

    /**
     * Find recent properties
     */
    List<Property> findTop10ByOrderByCreatedAtDesc();

    /**
     * Find properties by status
     */
    List<Property> findByPropertyStatus(String propertyStatus);

    /**
     * Find properties by price range
     */
    @Query("SELECT p FROM Property p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Property> findByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);

    /**
     * Find properties by bedrooms range
     */
    List<Property> findByBedroomsBetween(Integer minBedrooms, Integer maxBedrooms);

    /**
     * Find properties by city and property type
     */
    List<Property> findByCityAndPropertyType(String city, String propertyType);

    /**
     * Advanced search query
     */
    @Query("SELECT p FROM Property p WHERE " +
           "(:location IS NULL OR p.location LIKE %:location%) AND " +
           "(:city IS NULL OR p.city = :city) AND " +
           "(:propertyType IS NULL OR p.propertyType = :propertyType) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:minBedrooms IS NULL OR p.bedrooms >= :minBedrooms) AND " +
           "(:maxBedrooms IS NULL OR p.bedrooms <= :maxBedrooms) AND " +
           "(:furnishingStatus IS NULL OR p.furnishingStatus = :furnishingStatus) AND " +
           "(:propertyStatus IS NULL OR p.propertyStatus = :propertyStatus) AND " +
           "(:available IS NULL OR p.available = :available)")
    Page<Property> searchProperties(
            @Param("location") String location,
            @Param("city") String city,
            @Param("propertyType") String propertyType,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice,
            @Param("minBedrooms") Integer minBedrooms,
            @Param("maxBedrooms") Integer maxBedrooms,
            @Param("furnishingStatus") String furnishingStatus,
            @Param("propertyStatus") String propertyStatus,
            @Param("available") Boolean available,
            Pageable pageable
    );
}

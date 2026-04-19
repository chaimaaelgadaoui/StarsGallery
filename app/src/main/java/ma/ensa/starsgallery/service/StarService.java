package ma.ensa.starsgallery.service;

import ma.ensa.starsgallery.beans.Star;
import ma.ensa.starsgallery.dao.IDao;

import java.util.ArrayList;
import java.util.List;

public class StarService implements IDao<Star> {

    private List<Star> stars;
    private static StarService instance;

    private StarService() {
        stars = new ArrayList<>();
        seed();
    }

    public static StarService getInstance() {
        if (instance == null) {
            instance = new StarService();
        }
        return instance;
    }

    private void seed() {
        stars.add(new Star("Wentworth Miller",
                "android.resource://ma.ensa.starsgallery/mipmap/image1", 4.5f));

        stars.add(new Star("Dominic Purcell",
                "android.resource://ma.ensa.starsgallery/mipmap/image2", 4.2f));

        stars.add(new Star("Sarah Wayne Callies",
                "android.resource://ma.ensa.starsgallery/mipmap/image3", 4.7f));

        stars.add(new Star("William Fichtner",
                "android.resource://ma.ensa.starsgallery/mipmap/image4", 4.8f));
        stars.add(new Star("Robert Knepperr",
                "android.resource://ma.ensa.starsgallery/mipmap/image5", 4.5f));

        stars.add(new Star("Amaury Nolasco",
                "android.resource://ma.ensa.starsgallery/mipmap/image6", 4.2f));

        stars.add(new Star("Paul Adelstein",
                "android.resource://ma.ensa.starsgallery/mipmap/image7", 4.7f));

        stars.add(new Star("Wade Williams",
                "android.resource://ma.ensa.starsgallery/mipmap/image8", 4.8f));
    }

    @Override
    public boolean create(Star o) {
        return stars.add(o);
    }

    @Override
    public boolean update(Star o) {
        for (Star s : stars) {
            if (s.getId() == o.getId()) {
                s.setName(o.getName());
                s.setImg(o.getImg());
                s.setRating(o.getRating());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(Star o) {
        return stars.remove(o);
    }

    @Override
    public Star findById(int id) {
        for (Star s : stars) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    @Override
    public List<Star> findAll() {
        return stars;
    }
}

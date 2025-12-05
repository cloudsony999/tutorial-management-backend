package edu.tutorial.service.impl;

import edu.tutorial.entity.Tutorial;
import edu.tutorial.repository.TutorialRepository;
import edu.tutorial.service.TutorialService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TutorialServiceImpl implements TutorialService {

    private final  TutorialRepository tutorialRepository;

    @Override
    public List<Tutorial> getCompleteTutorials() {
        return tutorialRepository.findAll();
    }

    @Override
    public Tutorial getAnyTutorial(int id) {
        return tutorialRepository.findById(id).get();
    }

    @Override
    public Tutorial createTutorial(Tutorial tutorial) {
        return tutorialRepository.save(tutorial);
    }

    @Override
    public Tutorial updateTutorial(Integer id, Tutorial tutorial) {
        Tutorial temp=tutorialRepository.findById(id).get();
        temp.setTitle(tutorial.getTitle());
        temp.setDescription(tutorial.getDescription());
        temp.setPublished(tutorial.isPublished());
        return tutorialRepository.save(temp);
    }

    @Override
    public String deleteTutorial(Integer id) {
        tutorialRepository.deleteById(id);
        return "The tutorial with id " + id + " has been deleted....";
    }
}

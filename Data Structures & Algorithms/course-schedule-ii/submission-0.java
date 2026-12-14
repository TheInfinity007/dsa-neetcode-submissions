class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, Course> courses = new HashMap<>();
        Queue<Course> activeCourses = new LinkedList<>();

        // Create a map of course name and Course.
        IntStream.range(0, numCourses).forEach(n -> { courses.put(n, new Course(n)); });

        // System.out.println(courses);

        // Populate the prerequites and populate the dependencies and dependents
        for (int[] prerequisite : prerequisites) {
            Course mainCourse = courses.get(prerequisite[0]);
            Course dependOn = courses.get(prerequisite[1]);

            mainCourse.dependencies.add(dependOn);
            dependOn.dependents.add(mainCourse);
        }

        // Move all the course having 0 dependency to the activeCourse queue
        for (Course course : courses.values()) {
            if (course.dependencies.isEmpty()) {
                activeCourses.add(course);
            }
        }

        int[] res = new int[numCourses];
        int i = 0;
        // Process the active courses and remove them from the dependencies of other courses
        while (!activeCourses.isEmpty()) {
            Course course = activeCourses.poll();

            res[i++] = course.name;

            course.dependents.forEach(c -> {
                c.dependencies.remove(course);

                if (c.dependencies.isEmpty()) {
                    activeCourses.add(c);
                }
            });
        }

        if (i == numCourses) { // All the courses are completed
            return res;
        }

        return new int[] {};
    }
}

class Course {
    int name;
    Set<Course> dependents;
    Set<Course> dependencies;

    Course(int n) {
        this.name = n;
        this.dependents = new HashSet<>();
        this.dependencies = new HashSet<>();
    }
}

//
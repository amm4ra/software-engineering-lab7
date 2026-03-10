package com.example.androiduitesting;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.is;

import androidx.test.espresso.action.ViewActions;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest

public class MainActivityTest {
    @Rule
    public ActivityScenarioRule<MainActivity> scenario = new
    ActivityScenarioRule<MainActivity>(MainActivity.class);

    @Test
    public void testAddCity(){
        // Click on Add City button
        onView(withId(R.id.button_add)).perform(click());
        // Type "Edmonton" in the editText
        onView(withId(R.id.editText_name)).perform(ViewActions.typeText("Edmonton"));
        // Click on Confirm
        onView(withId(R.id.button_confirm)).perform(click());
        // Check if text "Edmonton" is matched with any of the textdisplayed on the screen
        onView(withText("Edmonton")).check(matches(isDisplayed()));
    }

    @Test
    public void testClearCity(){
        // Add first city to the list
        onView(withId(R.id.button_add)).perform(click());
        onView(withId(R.id.editText_name)).perform(ViewActions.typeText("Edmonton"));
        onView(withId(R.id.button_confirm)).perform(click());

        //Add another city to the list
        onView(withId(R.id.button_add)).perform(click());
        onView(withId(R.id.editText_name)).perform(ViewActions.typeText("Vancouver"));
        onView(withId(R.id.button_confirm)).perform(click());

        //Clear the list
        onView(withId(R.id.button_clear)).perform(click());
        onView(withText("Edmonton")).check(doesNotExist());
        onView(withText("Vancouver")).check(doesNotExist());
    }

    @Test
    public void testListView() {
        // Add a city
        onView(withId(R.id.button_add)).perform(click());
        onView(withId(R.id.editText_name)).perform(ViewActions.typeText("Edmonton"));
        onView(withId(R.id.button_confirm)).perform(click());

        // Check if in the Adapter view (given id of that adapter view),there is a data
        // (which is an instance of String) located at position zero.
        // If this data matches the text we provided then Voila! Our testshould pass
        // You can also use anything() in place of is(instanceOf(String.class)

        onData(is(instanceOf(String.class))).inAdapterView(withId(R.id.city_list)).atPosition(0).check(matches((withText("Edmonton"))));
    }

    @Test
    public void testSwitchToShowActivity() {

        // Add a city
        onView(withId(R.id.button_add)).perform(click());
        onView(withId(R.id.editText_name)).perform(typeText("Edmonton"));
        onView(withId(R.id.button_confirm)).perform(click());

        // Click the first item in the ListView
        onData(is(instanceOf(String.class)))
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // Check if ShowActivity layout is displayed
        onView(withId(R.id.city_name_text)).check(matches(isDisplayed()));
    }

    @Test
    public void testCityNameConsistencyAfterSwitch() {

        // Add city
        onView(withId(R.id.button_add)).perform(click());
        onView(withId(R.id.editText_name)).perform(typeText("Edmonton"));
        onView(withId(R.id.button_confirm)).perform(click());

        // Click the city in ListView
        onData(is(instanceOf(String.class)))
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // Verify ShowActivity displays correct name
        onView(withId(R.id.city_name_text))
                .check(matches(withText("Edmonton")));
    }

    @Test
    public void testBackButton() {

        // Add city
        onView(withId(R.id.button_add)).perform(click());
        onView(withId(R.id.editText_name)).perform(typeText("Edmonton"));
        onView(withId(R.id.button_confirm)).perform(click());

        // Click the city
        onData(is(instanceOf(String.class)))
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // Click back button in ShowActivity
        onView(withId(R.id.back_button)).perform(click());

        // Verify MainActivity is visible again
        onView(withId(R.id.city_list)).check(matches(isDisplayed()));
    }

//    @Test
//    public void testCityNameConsistency() {
//        String city = "Vancouver";
//        onView(withId(R.id.button_add)).perform(click());
//        onView(withId(R.id.editText_name)).perform(typeText(city), closeSoftKeyboard());
//        onView(withId(R.id.button_confirm)).perform(click());
//
//        // Click on the city in the list
//        onData(is(instanceOf(String.class)))
//                .inAdapterView(withId(R.id.city_list))
//                .atPosition(0)
//                .perform(click());
//
//        // Check if the TextView in ShowActivity shows the correct city name
//        onView(withId(R.id.city_name_text)).check(matches(withText(city)));
//    }
//
//    @Test
//    public void testBackButton() {
//        // 1. Add city and click it
//        onView(withId(R.id.button_add)).perform(click());
//        onView(withId(R.id.editText_name)).perform(typeText("Edmonton"), closeSoftKeyboard());
//        onView(withId(R.id.button_confirm)).perform(click());
//
//        onData(is(instanceOf(String.class)))
//                .inAdapterView(withId(R.id.city_list))
//                .atPosition(0)
//                .perform(click());
//
//        // 2. Wait for ShowActivity to load by checking for the back button
//        onView(withId(R.id.back_button)).check(matches(isDisplayed()));
//
//        // 3. Click the back button
//        onView(withId(R.id.back_button)).perform(click());
//
//        // 4. Wait for MainActivity to load by checking for the add button
//        onView(withId(R.id.button_add)).check(matches(isDisplayed()));
//    }
}

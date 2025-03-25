package com.example.listprocessor;

import java.util.LinkedList;

import javax.inject.Inject;
import javax.inject.Singleton;

//////////////////////////////////////////////////////////////////////////
//
//  Singleton class BoatList, for creating/managing a single
//  instance of a list of Boats. This is necessary to keep track of
//  objects (boats) while every method, assignment or statements calls
//  for it.
//
//////////////////////////////////////////////////////////////////////////

@Singleton
public class BoatList extends LinkedList<Boat>
{
    @Inject
    BoatList()
    {
        // default constructor
    }

} // end StringList

import React, { useEffect, useRef, useState } from 'react'
import ChildChild from './ChildChild'

const Parent = () => {
  const[count,setcount]=useState(0);
  const foc = useRef();
  const add=()=>{
    setcount(count+1);
  }
  const sub=()=>{
    setcount(count-1);
  }
  useEffect(()=>{
    console.log("useeffect without dependency");
  })
  useEffect(()=>{
    console.log("useeffect with empty dependency");
    foc.current.focus();
  },[])
  useEffect(()=>{
    console.log("useeffect with specific dependency");
  },[count])

  return (
    <div>
       <ChildChild name = "Here is the counter app"></ChildChild> 
       <h1>{count}</h1>
       <button onClick={add}>Inc</button>
       <button onClick={sub}>Dec</button>
       <input type='text' ref ={foc}></input>

    </div>
  )
}

export default Parent
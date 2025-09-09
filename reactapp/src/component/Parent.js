import React, { useEffect, useState } from 'react'
import ChildChild from './ChildChild'

const Parent = () => {
  const[count,setcount]=useState(0);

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

    </div>
  )
}

export default Parent
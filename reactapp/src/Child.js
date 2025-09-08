import React, { useEffect, useRef, useState } from 'react'

const Child = (props) => {

    const[count,setcount]=useState(0);
    const foc = useRef();
    const add = ()=>{
        setcount(count+1);
    }
    const sub =()=>{
        setcount(count-1);
    }
    useEffect(()=>{
        console.log("use effect without dependency");
    })
    useEffect(()=>{
        console.log("use effect empty dependency");
        foc.current.focus();
    },[])
    useEffect(()=>{
        console.log("use effect specific dependency");
    },[count])

  return (
    <div>
        <h1>{props.message}</h1>
        <h1>{count}</h1>
        <button onClick={add}>Inc</button><br></br>
        <button onClick={sub}>Dec</button>
        <input type='text' ref={foc}></input>

    </div>
  )
}

export default Child
import React, { useState } from 'react'
import ChildChild from './ChildChild'

const Parent = () => {
  const[count,setcount]=useState(0);

  return (
    <div>
       <ChildChild name = "Here is the counter app"></ChildChild> 
       <h1>{count}</h1>
    </div>
  )
}

export default Parent
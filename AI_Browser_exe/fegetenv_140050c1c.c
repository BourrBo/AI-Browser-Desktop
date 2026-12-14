// fegetenv @ 140050c1c

/* Library Function - Single Match
    fegetenv
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined8 fegetenv(uint *param_1)

{
  uint uVar1;
  
  uVar1 = FUN_14004cf14();
  *param_1 = uVar1;
  uVar1 = FUN_14004cff8();
  param_1[1] = uVar1;
  return 0;
}


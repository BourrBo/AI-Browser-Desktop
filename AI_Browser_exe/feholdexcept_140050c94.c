// feholdexcept @ 140050c94

/* Library Function - Single Match
    feholdexcept
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined8 feholdexcept(undefined8 *param_1)

{
  bool bVar1;
  undefined8 uVar2;
  undefined7 extraout_var;
  uint local_res10;
  undefined4 uStackX_14;
  
  local_res10 = 0;
  uStackX_14 = 0;
  uVar2 = fegetenv(&local_res10);
  if ((int)uVar2 == 0) {
    uVar2 = CONCAT44(uStackX_14,local_res10);
    local_res10 = local_res10 | 0x1f;
    *param_1 = uVar2;
    bVar1 = FUN_140050c3c(&local_res10);
    if ((int)CONCAT71(extraout_var,bVar1) == 0) {
      FUN_1400516d0();
      return 0;
    }
  }
  return 1;
}


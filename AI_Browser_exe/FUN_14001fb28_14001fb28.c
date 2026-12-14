// FUN_14001fb28 @ 14001fb28

HMODULE FUN_14001fb28(HMODULE param_1,LPCWSTR param_2)

{
  undefined8 uVar1;
  longlong *plVar2;
  HMODULE pHVar3;
  longlong *local_res18;
  
  *(undefined8 *)param_1 = 0;
  pHVar3 = FUN_14002193c((HMODULE)&local_res18,param_2);
  if (param_1 != pHVar3) {
    uVar1 = *(undefined8 *)pHVar3;
    *(undefined8 *)pHVar3 = 0;
    plVar2 = *(longlong **)param_1;
    *(undefined8 *)param_1 = uVar1;
    if (plVar2 != (longlong *)0x0) {
      if ((HMODULE)plVar2[4] != (HMODULE)0x0) {
        FUN_14001e578((HMODULE)plVar2[4]);
      }
      FID_conflict__Tidy_deallocate(plVar2);
      thunk_FUN_14002d0c8(plVar2);
    }
  }
  if (local_res18 != (longlong *)0x0) {
    if ((HMODULE)local_res18[4] != (HMODULE)0x0) {
      FUN_14001e578((HMODULE)local_res18[4]);
    }
    FID_conflict__Tidy_deallocate(local_res18);
    thunk_FUN_14002d0c8(local_res18);
  }
  return param_1;
}


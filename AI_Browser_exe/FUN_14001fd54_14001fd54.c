// FUN_14001fd54 @ 14001fd54

void FUN_14001fd54(undefined8 *param_1)

{
  undefined8 *puVar1;
  longlong *plVar2;
  
  puVar1 = (undefined8 *)*param_1;
  if (puVar1 != (undefined8 *)0x0) {
    plVar2 = (longlong *)*puVar1;
    if (plVar2 != (longlong *)0x0) {
      if ((HMODULE)plVar2[4] != (HMODULE)0x0) {
        FUN_14001e578((HMODULE)plVar2[4]);
      }
      FID_conflict__Tidy_deallocate(plVar2);
      thunk_FUN_14002d0c8(plVar2);
    }
    thunk_FUN_14002d0c8(puVar1);
  }
  return;
}


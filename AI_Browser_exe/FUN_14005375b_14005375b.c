// FUN_14005375b @ 14005375b

undefined8 FUN_14005375b(undefined8 param_1,longlong param_2)

{
  undefined8 *puVar1;
  undefined8 uVar2;
  longlong *plVar3;
  undefined8 *puVar4;
  
  puVar4 = FUN_140021eb4((undefined8 *)(param_2 + 0x40),*(ushort **)(param_2 + 0x38));
  puVar1 = *(undefined8 **)(param_2 + 0x30);
  if (puVar1 != puVar4) {
    uVar2 = *puVar4;
    *puVar4 = 0;
    plVar3 = (longlong *)*puVar1;
    *puVar1 = uVar2;
    if (plVar3 != (longlong *)0x0) {
      if (plVar3[4] != 0) {
        FUN_14001e578((HMODULE)plVar3[4]);
      }
      FID_conflict__Tidy_deallocate(plVar3);
      thunk_FUN_14002d0c8(plVar3);
    }
  }
  plVar3 = *(longlong **)(param_2 + 0x40);
  if (plVar3 != (longlong *)0x0) {
    if (plVar3[4] != 0) {
      FUN_14001e578((HMODULE)plVar3[4]);
    }
    FID_conflict__Tidy_deallocate(plVar3);
    thunk_FUN_14002d0c8(plVar3);
  }
  return 0;
}


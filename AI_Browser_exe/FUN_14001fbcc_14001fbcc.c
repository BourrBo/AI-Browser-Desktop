// FUN_14001fbcc @ 14001fbcc

undefined2 * FUN_14001fbcc(undefined2 *param_1,longlong *param_2)

{
  longlong *plVar1;
  longlong *plVar2;
  
  *(undefined8 *)(param_1 + 8) = 0;
  *(undefined8 *)(param_1 + 0xc) = 0;
  *(undefined8 *)(param_1 + 0x10) = 0;
  plVar2 = (longlong *)(param_1 + 0x14);
  *plVar2 = 0;
  *(undefined8 *)(param_1 + 0x18) = 0;
  *(undefined8 *)(param_1 + 0x1c) = 0;
  *(undefined8 *)(param_1 + 0x20) = 7;
  *(undefined2 *)plVar2 = 0;
  if (plVar2 != param_2) {
    plVar1 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      plVar1 = (longlong *)*param_2;
    }
    FID_conflict_assign(plVar2,plVar1,param_2[2]);
  }
  *param_1 = 0;
  *(undefined1 *)(param_1 + 1) = 0;
  *(undefined8 *)(param_1 + 4) = 0;
  return param_1;
}


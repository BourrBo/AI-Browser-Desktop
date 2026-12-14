// FUN_140008a40 @ 140008a40

longlong * FUN_140008a40(longlong *param_1,longlong *param_2,undefined8 *param_3)

{
  byte bVar1;
  undefined8 *puVar2;
  longlong *plVar3;
  undefined8 *local_48;
  undefined8 uStack_40;
  undefined8 local_38;
  LPVOID local_30;
  undefined8 *local_28;
  undefined8 uStack_20;
  longlong local_18;
  
  FUN_140002234(param_1,&local_28,param_3);
  if ((*(char *)(local_18 + 0x19) == '\0') &&
     (bVar1 = FUN_140003f74(param_3,(undefined8 *)(local_18 + 0x20)), bVar1 == 0)) {
    *param_2 = local_18;
    *(undefined1 *)(param_2 + 1) = 0;
    return param_2;
  }
  if (param_1[1] != 0x3ffffffffffffff) {
    local_48 = param_3;
    puVar2 = FUN_140007b70(&local_38,param_1,*param_1,&DAT_140055e2c,&local_48);
    plVar3 = (longlong *)puVar2[1];
    puVar2[1] = 0;
    if ((local_30 != (LPVOID)0x0) &&
       (FUN_140004ccc((longlong *)((longlong)local_30 + 0x28)), local_30 != (LPVOID)0x0)) {
      thunk_FUN_14002d0c8(local_30);
    }
    local_48 = local_28;
    uStack_40 = uStack_20;
    plVar3 = FUN_1400047e0(param_1,(longlong *)&local_48,plVar3);
    *param_2 = (longlong)plVar3;
    *(undefined1 *)(param_2 + 1) = 1;
    return param_2;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140004c04();
}


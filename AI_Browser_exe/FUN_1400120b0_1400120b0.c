// FUN_1400120b0 @ 1400120b0

longlong *
FUN_1400120b0(longlong *param_1,undefined8 *param_2,undefined8 *param_3,longlong *param_4)

{
  longlong lVar1;
  LPVOID pvVar2;
  byte bVar3;
  longlong *plVar4;
  undefined8 *puVar5;
  LPVOID *ppvVar6;
  undefined8 *local_78;
  undefined8 uStack_70;
  LPVOID local_68;
  longlong local_60;
  longlong local_58;
  LPVOID local_50;
  undefined8 *local_48;
  undefined8 uStack_40;
  longlong *local_38;
  
  FUN_140002234(param_1,&local_48,param_2);
  plVar4 = local_38;
  if (((*(char *)((longlong)local_38 + 0x19) == '\0') &&
      (bVar3 = FUN_140003f74(param_2,local_38 + 4), bVar3 == 0)) && (plVar4 != (longlong *)*param_1)
     ) {
    plVar4 = FUN_140008a40(plVar4 + 5,&local_58,param_3);
    if ((longlong *)(*plVar4 + 0x28) == param_4) {
      return param_1;
    }
    FUN_140007d10((longlong *)(*plVar4 + 0x28),(longlong *)*param_4,param_4[1] - *param_4 >> 5);
    return param_1;
  }
  local_68 = (LPVOID)0x0;
  local_60 = 0;
  local_68 = (LPVOID)FUN_140026798(0x40);
  *(LPVOID *)local_68 = local_68;
  *(LPVOID *)((longlong)local_68 + 8) = local_68;
  *(LPVOID *)((longlong)local_68 + 0x10) = local_68;
  *(undefined2 *)((longlong)local_68 + 0x18) = 0x101;
  FUN_140002234((longlong *)&local_68,&local_48,param_3);
  if ((*(char *)((longlong)local_38 + 0x19) != '\0') ||
     (bVar3 = FUN_140003f74(param_3,local_38 + 4), bVar3 != 0)) {
    if (local_60 == 0x3ffffffffffffff) {
                    /* WARNING: Subroutine does not return */
      FUN_140004c04();
    }
    local_78 = param_3;
    puVar5 = FUN_140007b70(&local_58,&local_68,local_68,&DAT_140055e2c,&local_78);
    plVar4 = (longlong *)puVar5[1];
    puVar5[1] = 0;
    if ((local_50 != (LPVOID)0x0) &&
       (FUN_140004ccc((longlong *)((longlong)local_50 + 0x28)), local_50 != (LPVOID)0x0)) {
      thunk_FUN_14002d0c8(local_50);
    }
    local_78 = local_48;
    uStack_70 = uStack_40;
    local_38 = FUN_1400047e0((longlong *)&local_68,(longlong *)&local_78,plVar4);
  }
  if (local_38 + 5 != param_4) {
    FUN_140007d10(local_38 + 5,(longlong *)*param_4,param_4[1] - *param_4 >> 5);
  }
  plVar4 = FUN_140008b44(param_1,&local_58,param_2);
  lVar1 = *plVar4;
  ppvVar6 = (LPVOID *)(lVar1 + 0x28);
  if (ppvVar6 != &local_68) {
    pvVar2 = *ppvVar6;
    FUN_1400020b8(ppvVar6,ppvVar6,*(longlong **)((longlong)pvVar2 + 8));
    *(LPVOID *)((longlong)pvVar2 + 8) = pvVar2;
    *(LPVOID *)pvVar2 = pvVar2;
    *(LPVOID *)((longlong)pvVar2 + 0x10) = pvVar2;
    *(undefined8 *)(lVar1 + 0x30) = 0;
    FUN_140001c90((longlong *)ppvVar6,(longlong *)&local_68);
  }
  FUN_1400020b8(&local_68,&local_68,*(longlong **)((longlong)local_68 + 8));
  thunk_FUN_14002d0c8(local_68);
  return param_1;
}


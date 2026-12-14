// FUN_1400529b2 @ 1400529b2

undefined8 FUN_1400529b2(undefined8 param_1,longlong param_2)

{
  int iVar1;
  longlong *plVar2;
  uint uVar3;
  
  plVar2 = *(longlong **)(param_2 + 0x90);
  iVar1 = *(int *)(*plVar2 + 4);
  uVar3 = ~-(uint)(*(longlong *)((longlong)plVar2 + (longlong)iVar1 + 0x48) != 0) & 4 |
          *(uint *)((longlong)plVar2 + (longlong)iVar1 + 0x10) & 0x17 | 4;
  *(uint *)((longlong)plVar2 + (longlong)iVar1 + 0x10) = uVar3;
  if ((*(uint *)((longlong)plVar2 + (longlong)iVar1 + 0x14) & uVar3) != 0) {
                    /* WARNING: Subroutine does not return */
    _CxxThrowException((void *)0x0,(ThrowInfo *)0x0);
  }
  return 0;
}


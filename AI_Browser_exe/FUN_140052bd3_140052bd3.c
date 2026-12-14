// FUN_140052bd3 @ 140052bd3

void FUN_140052bd3(undefined8 param_1,longlong param_2)

{
  longlong lVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  longlong *plVar4;
  
  lVar1 = *(longlong *)(param_2 + 0xa8);
  puVar2 = *(undefined8 **)(param_2 + 0x98);
  FUN_140002b64(puVar2 + lVar1 * 4,puVar2 + lVar1 * 8,puVar2);
  puVar3 = *(undefined8 **)(param_2 + 0x20);
  FUN_14001704c(puVar2 + lVar1 * 8,(longlong *)*puVar3,puVar2 + lVar1 * 4);
  plVar4 = *(longlong **)(param_2 + 0x30);
  FUN_140001ef0(plVar4,(longlong *)*puVar3);
  *puVar3 = plVar4;
                    /* WARNING: Subroutine does not return */
  _CxxThrowException((void *)0x0,(ThrowInfo *)0x0);
}


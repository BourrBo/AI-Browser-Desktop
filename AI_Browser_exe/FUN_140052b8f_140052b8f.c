// FUN_140052b8f @ 140052b8f

void FUN_140052b8f(undefined8 param_1,longlong param_2)

{
  longlong lVar1;
  longlong *plVar2;
  
  lVar1 = *(longlong *)(param_2 + 0x98);
  plVar2 = *(longlong **)(param_2 + 0x20);
  FUN_140001ef0((longlong *)(*(longlong *)(param_2 + 0xa8) * 0x20 + lVar1),(longlong *)*plVar2);
  *plVar2 = lVar1;
                    /* WARNING: Subroutine does not return */
  _CxxThrowException((void *)0x0,(ThrowInfo *)0x0);
}


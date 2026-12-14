// FUN_14002cf64 @ 14002cf64

void FUN_14002cf64(wchar_t *param_1,wchar_t *param_2,wchar_t *param_3,uint param_4,uintptr_t param_5
                  ,longlong *param_6)

{
  __acrt_ptd *p_Var1;
  ulonglong *puVar2;
  byte bVar3;
  
  p_Var1 = FUN_14002ccac(param_6);
  if (((p_Var1 == (__acrt_ptd *)0x0) || (*(longlong *)(p_Var1 + 0x3b8) == 0)) &&
     (puVar2 = (ulonglong *)FUN_14002cd18(0x140073ab8,(longlong)param_6),
     bVar3 = (byte)DAT_140071348 & 0x3f,
     (*puVar2 ^ DAT_140071348) >> bVar3 == 0 && (*puVar2 ^ DAT_140071348) << 0x40 - bVar3 == 0)) {
                    /* WARNING: Subroutine does not return */
    _invoke_watson(param_1,param_2,param_3,param_4,param_5);
  }
  (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1,param_2,param_3,param_4,param_5);
  return;
}


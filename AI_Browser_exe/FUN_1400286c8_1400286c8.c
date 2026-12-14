// FUN_1400286c8 @ 1400286c8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_1400286c8(undefined8 *param_1,ULONG_PTR param_2,ULONG_PTR param_3,ULONG_PTR param_4,
                  ULONG_PTR param_5,ULONG_PTR param_6,int param_7,undefined8 param_8,
                  undefined8 param_9,undefined8 *param_10,byte param_11)

{
  undefined1 auStackY_e8 [32];
  EXCEPTION_RECORD local_b8;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_e8;
  local_b8._0_8_ = _DAT_140059650;
  local_b8.ExceptionRecord = _UNK_140059658;
  local_b8.ExceptionAddress = _DAT_140059660;
  local_b8._24_8_ = _UNK_140059668;
  local_b8.ExceptionInformation[9] = _UNK_1400596b8;
  local_b8.ExceptionInformation[10]._0_4_ = _DAT_1400596c0;
  local_b8.ExceptionInformation[10]._4_4_ = _UNK_1400596c4;
  local_b8.ExceptionInformation[0xb]._0_4_ = _UNK_1400596c8;
  local_b8.ExceptionInformation[0xb]._4_4_ = _UNK_1400596cc;
  local_b8.ExceptionInformation[0xc]._0_4_ = _DAT_1400596d0;
  local_b8.ExceptionInformation[0xc]._4_4_ = _UNK_1400596d4;
  local_b8.ExceptionInformation[0xd]._0_4_ = _UNK_1400596d8;
  local_b8.ExceptionInformation[0xd]._4_4_ = _UNK_1400596dc;
  local_b8.ExceptionInformation[0xe] = DAT_1400596e0;
  local_b8.ExceptionInformation[0] = (ULONG_PTR)__FrameHandler3::CxxCallCatchBlock;
  local_b8.ExceptionInformation[2] = param_5;
  local_b8.ExceptionInformation[3] = (ULONG_PTR)param_7;
  local_b8.ExceptionInformation[5] = param_6;
  local_b8.ExceptionInformation[7] = (ULONG_PTR)param_11;
  local_b8.ExceptionInformation[8] = 0x19930520;
  local_b8.ExceptionInformation[1] = param_4;
  local_b8.ExceptionInformation[4] = param_3;
  local_b8.ExceptionInformation[6] = param_2;
  RtlUnwindEx((PVOID)*param_1,(PVOID)*param_10,&local_b8,(PVOID)0x0,(PCONTEXT)param_10[5],
              (PUNWIND_HISTORY_TABLE)param_10[8]);
  return;
}


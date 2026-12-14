// FUN_1400348e0 @ 1400348e0

int FUN_1400348e0(FILE *param_1,LARGE_INTEGER param_2,DWORD param_3,longlong *param_4)

{
  uint *puVar1;
  int iVar2;
  ulonglong uVar3;
  LARGE_INTEGER LVar4;
  longlong lVar5;
  
  if ((*(uint *)((longlong)&param_1->_base + 4) >> 0xd & 1) == 0) {
    *(undefined1 *)(param_4 + 6) = 1;
    iVar2 = -1;
    *(undefined4 *)((longlong)param_4 + 0x2c) = 0x16;
  }
  else {
    LOCK();
    puVar1 = (uint *)((longlong)&param_1->_base + 4);
    *puVar1 = *puVar1 & 0xfffffff7;
    UNLOCK();
    uVar3 = FUN_1400347f8((longlong *)param_1,param_2.QuadPart,param_3);
    if ((char)uVar3 == '\0') {
      if (param_3 == 1) {
        LVar4 = thunk_FUN_140043818(param_1,param_4);
        param_2.QuadPart = param_2.QuadPart + LVar4.QuadPart;
        param_3 = 0;
      }
      FUN_140033e70(param_1,param_4);
      param_1->_ptr = *(char **)&param_1->_cnt;
      *(undefined4 *)&param_1->_base = 0;
      if ((*(uint *)((longlong)&param_1->_base + 4) >> 2 & 1) == 0) {
        if ((((byte)*(undefined4 *)((longlong)&param_1->_base + 4) & 0x41) == 0x41) &&
           ((*(uint *)((longlong)&param_1->_base + 4) >> 8 & 1) == 0)) {
          param_1->_charbuf = 0x200;
        }
      }
      else {
        LOCK();
        puVar1 = (uint *)((longlong)&param_1->_base + 4);
        *puVar1 = *puVar1 & 0xfffffffc;
        UNLOCK();
      }
      lVar5 = thunk_FUN_140044a9c(param_1->_flag,param_2,param_3,(longlong)param_4);
      iVar2 = (lVar5 != -1) - 1;
    }
    else {
      iVar2 = 0;
    }
  }
  return iVar2;
}


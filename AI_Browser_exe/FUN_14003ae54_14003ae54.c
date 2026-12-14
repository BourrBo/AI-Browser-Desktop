// FUN_14003ae54 @ 14003ae54

ulong FUN_14003ae54(undefined8 *param_1,char *param_2,char *param_3,FILE *param_4,int param_5)

{
  uint *puVar1;
  ulong *puVar2;
  FILE *pFVar3;
  ulong local_28;
  
  if (param_1 != (undefined8 *)0x0) {
    *param_1 = 0;
    if (param_2 == (char *)0x0) {
      puVar2 = __doserrno();
      *puVar2 = 9;
      return 9;
    }
    if ((param_3 != (char *)0x0) && (param_4 != (FILE *)0x0)) {
      if (*param_2 == '\0') {
        puVar2 = __doserrno();
        *puVar2 = 0x16;
        return 0x16;
      }
      local_28 = 0;
      FUN_1400339e4((longlong)param_4);
      if ((*(uint *)((longlong)&param_4->_base + 4) >> 0xd & 1) != 0) {
        FUN_140033b20(param_4);
      }
      param_4->_ptr = (char *)0x0;
      *(undefined8 *)&param_4->_cnt = 0;
      *(undefined4 *)&param_4->_base = 0;
      LOCK();
      *(undefined4 *)((longlong)&param_4->_base + 4) = 0;
      UNLOCK();
      LOCK();
      puVar1 = (uint *)((longlong)&param_4->_base + 4);
      *puVar1 = *puVar1 | 0x2000;
      UNLOCK();
      pFVar3 = _openfile(param_2,param_3,param_5,param_4);
      *param_1 = pFVar3;
      if (pFVar3 == (FILE *)0x0) {
        LOCK();
        puVar1 = (uint *)((longlong)&param_4->_base + 4);
        *puVar1 = *puVar1 & 0xffffdfff;
        UNLOCK();
        puVar2 = __doserrno();
        local_28 = *puVar2;
      }
      FUN_1400339f0((longlong)param_4);
      return local_28;
    }
  }
  puVar2 = __doserrno();
  *puVar2 = 0x16;
  FUN_14002d030();
  return 0x16;
}


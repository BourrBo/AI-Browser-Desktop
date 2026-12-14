// FUN_140044cdc @ 140044cdc

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulonglong FUN_140044cdc(FILE *param_1)

{
  uint *puVar1;
  uint uVar2;
  FILE *pFVar3;
  LPVOID pvVar4;
  longlong *plVar5;
  
  pFVar3 = (FILE *)FUN_140044c90(param_1);
  if ((char)pFVar3 != '\0') {
    pFVar3 = (FILE *)FUN_14003392c(1);
    if (param_1 == pFVar3) {
      plVar5 = &DAT_140074578;
    }
    else {
      pFVar3 = (FILE *)FUN_14003392c(2);
      if (param_1 != pFVar3) goto LAB_140044d96;
      plVar5 = &DAT_140074580;
    }
    _DAT_140073ad0 = _DAT_140073ad0 + 1;
    uVar2 = *(uint *)((longlong)&param_1->_base + 4);
    pFVar3 = (FILE *)(ulonglong)uVar2;
    if ((uVar2 & 0x4c0) == 0) {
      LOCK();
      puVar1 = (uint *)((longlong)&param_1->_base + 4);
      *puVar1 = *puVar1 | 0x282;
      UNLOCK();
      if (*plVar5 == 0) {
        pvVar4 = _malloc_base(0x1000);
        *plVar5 = (longlong)pvVar4;
        pFVar3 = (FILE *)FUN_1400403b4((LPVOID)0x0);
      }
      if (*plVar5 == 0) {
        *(undefined4 *)&param_1->_base = 2;
        *(int **)&param_1->_cnt = &param_1->_file;
        param_1->_ptr = (char *)&param_1->_file;
        param_1->_charbuf = 2;
      }
      else {
        *(longlong *)&param_1->_cnt = *plVar5;
        pFVar3 = (FILE *)*plVar5;
        param_1->_ptr = (char *)pFVar3;
        *(undefined4 *)&param_1->_base = 0x1000;
        param_1->_charbuf = 0x1000;
      }
      return CONCAT71((int7)((ulonglong)pFVar3 >> 8),1);
    }
  }
LAB_140044d96:
  return (ulonglong)pFVar3 & 0xffffffffffffff00;
}


// FUN_140024c38 @ 140024c38

void FUN_140024c38(void)

{
  int iVar1;
  int iVar2;
  LPCRITICAL_SECTION lpCriticalSection;
  
  LOCK();
  iVar2 = DAT_1400712d0 + -1;
  UNLOCK();
  iVar1 = DAT_1400712d0 + -1;
  DAT_1400712d0 = iVar2;
  if (iVar1 < 0) {
    lpCriticalSection = (LPCRITICAL_SECTION)&DAT_140072d90;
    do {
      DeleteCriticalSection(lpCriticalSection);
      lpCriticalSection = lpCriticalSection + 1;
    } while (lpCriticalSection != (LPCRITICAL_SECTION)&DAT_140072ed0);
  }
  return;
}


// FUN_140051410 @ 140051410

undefined4 FUN_140051410(uint param_1,LARGE_INTEGER param_2,longlong *param_3)

{
  int iVar1;
  BOOL BVar2;
  DWORD DVar3;
  LARGE_INTEGER LVar4;
  longlong lVar5;
  wchar_t *pwVar6;
  undefined8 uVar7;
  HANDLE hFile;
  longlong lVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  uint uVar11;
  
  LVar4.QuadPart = FUN_140044bec(param_1,(LARGE_INTEGER)0x0,1);
  lVar5 = FUN_140044bec(param_1,(LARGE_INTEGER)0x0,2);
  lVar8 = param_2.QuadPart - lVar5;
  if ((LVar4.QuadPart == -1) || (lVar5 == -1)) {
    if ((char)param_3[6] == '\0') {
      uVar10 = 0x16;
    }
    else {
      uVar10 = *(undefined4 *)((longlong)param_3 + 0x2c);
    }
  }
  else {
    uVar9 = 0;
    if (lVar8 < 1) {
      uVar10 = 0;
      if (lVar8 < 0) {
        lVar5 = FUN_140044bec(param_1,param_2,0);
        uVar10 = uVar9;
        if (lVar5 == -1) {
          if ((char)param_3[6] != '\0') {
            uVar10 = *(undefined4 *)((longlong)param_3 + 0x2c);
          }
        }
        else {
          hFile = (HANDLE)FUN_14004a1e4(param_1);
          BVar2 = SetEndOfFile(hFile);
          if (BVar2 == 0) {
            DVar3 = GetLastError();
            *(undefined1 *)(param_3 + 7) = 1;
            uVar10 = 0xd;
            *(DWORD *)((longlong)param_3 + 0x34) = DVar3;
            *(undefined1 *)(param_3 + 6) = 1;
            *(undefined4 *)((longlong)param_3 + 0x2c) = 0xd;
          }
        }
      }
    }
    else {
      pwVar6 = _calloc_base(0x1000,1);
      if (pwVar6 == (wchar_t *)0x0) {
        uVar9 = 0xc;
        *(undefined1 *)(param_3 + 6) = 1;
        *(undefined4 *)((longlong)param_3 + 0x2c) = 0xc;
      }
      else {
        uVar7 = FUN_14003d93c(param_1,0x8000);
        do {
          uVar11 = (uint)lVar8;
          if (0xfff < lVar8) {
            uVar11 = 0x1000;
          }
          iVar1 = FUN_14004333c(param_1,pwVar6,uVar11,param_3);
          if (iVar1 == -1) {
            if (((char)param_3[7] != '\0') && (*(int *)((longlong)param_3 + 0x34) == 5)) {
              *(undefined1 *)(param_3 + 6) = 1;
              *(undefined4 *)((longlong)param_3 + 0x2c) = 0xd;
            }
            if ((char)param_3[6] != '\0') {
              uVar9 = *(undefined4 *)((longlong)param_3 + 0x2c);
            }
            goto LAB_140051501;
          }
          lVar8 = lVar8 - iVar1;
        } while (0 < lVar8);
        FUN_14003d93c(param_1,(int)uVar7);
      }
LAB_140051501:
      FUN_1400403b4(pwVar6);
      uVar10 = uVar9;
    }
  }
  FUN_140044bec(param_1,LVar4,0);
  return uVar10;
}


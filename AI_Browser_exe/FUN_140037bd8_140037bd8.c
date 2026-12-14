// FUN_140037bd8 @ 140037bd8

undefined4 FUN_140037bd8(ulonglong *param_1)

{
  int *piVar1;
  char cVar2;
  int iVar3;
  undefined8 uVar4;
  ulonglong uVar5;
  longlong *plVar6;
  byte bVar7;
  char *pcVar8;
  ulonglong *puVar9;
  undefined4 uVar10;
  
  plVar6 = (longlong *)param_1[1];
  uVar10 = 0xffffffff;
  if (param_1[0x8c] == 0) {
    *(undefined1 *)(plVar6 + 6) = 1;
    *(undefined4 *)((longlong)plVar6 + 0x2c) = 0x16;
LAB_140037f3d:
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,plVar6);
  }
  else {
    pcVar8 = (char *)param_1[2];
    if (pcVar8 == (char *)0x0) {
      *(undefined1 *)(plVar6 + 6) = 1;
      *(undefined4 *)((longlong)plVar6 + 0x2c) = 0x16;
      FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,(longlong *)param_1[1]);
      uVar10 = 0xffffffff;
    }
    else {
      iVar3 = (int)param_1[0x8d] + 1;
      *(int *)(param_1 + 0x8d) = iVar3;
      while (iVar3 != 2) {
        *(undefined4 *)(param_1 + 9) = 0;
        *(undefined1 *)((longlong)param_1 + 0x24) = 0;
        cVar2 = *pcVar8;
        while( true ) {
          pcVar8 = pcVar8 + 1;
          param_1[2] = (ulonglong)pcVar8;
          *(char *)((longlong)param_1 + 0x39) = cVar2;
          if ((cVar2 == '\0') || ((int)param_1[4] < 0)) break;
          bVar7 = 0;
          if ((byte)(cVar2 - 0x20U) < 0x5b) {
            bVar7 = (&DAT_14005d0d1)[(ulonglong)((int)cVar2 - 0x20U & 0x7f) * 2];
          }
          bVar7 = (&DAT_14005d0d0)
                  [(ulonglong)((uint)bVar7 * 9 + (uint)*(byte *)((longlong)param_1 + 0x24) & 0x7f) *
                   2];
          *(byte *)((longlong)param_1 + 0x24) = bVar7;
          if (7 < bVar7) goto LAB_140037f2a;
          if (bVar7 == 0) {
            plVar6 = (longlong *)param_1[1];
            *(undefined1 *)((longlong)param_1 + 0x4c) = 0;
            if ((char)plVar6[5] == '\0') {
              FUN_140039d50(plVar6);
            }
            cVar2 = *(char *)((longlong)param_1 + 0x39);
            if ((-2 < cVar2) &&
               ((*(ushort *)(*(longlong *)plVar6[3] + (longlong)cVar2 * 2) & 0x8000) != 0)) {
              uVar5 = param_1[0x8c];
              if (*(longlong *)(uVar5 + 0x10) == *(longlong *)(uVar5 + 8)) {
                if (*(char *)(uVar5 + 0x18) == '\0') {
                  *(undefined4 *)(param_1 + 4) = 0xffffffff;
                }
                else {
                  *(int *)(param_1 + 4) = (int)param_1[4] + 1;
                }
              }
              else {
                *(int *)(param_1 + 4) = (int)param_1[4] + 1;
                *(longlong *)(uVar5 + 0x10) = *(longlong *)(uVar5 + 0x10) + 1;
                **(char **)param_1[0x8c] = cVar2;
                *(longlong *)param_1[0x8c] = *(longlong *)param_1[0x8c] + 1;
              }
              cVar2 = *(char *)param_1[2];
              param_1[2] = (ulonglong)((char *)param_1[2] + 1);
              *(char *)((longlong)param_1 + 0x39) = cVar2;
              if (cVar2 == '\0') {
                uVar5 = param_1[1];
                *(undefined1 *)(uVar5 + 0x30) = 1;
                *(undefined4 *)(uVar5 + 0x2c) = 0x16;
                FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,
                              (longlong *)param_1[1]);
                goto LAB_140037f2a;
              }
            }
            uVar5 = param_1[0x8c];
            if (*(longlong *)(uVar5 + 0x10) == *(longlong *)(uVar5 + 8)) {
              if (*(char *)(uVar5 + 0x18) == '\0') {
                *(undefined4 *)(param_1 + 4) = 0xffffffff;
              }
              else {
                *(int *)(param_1 + 4) = (int)param_1[4] + 1;
              }
            }
            else {
              *(int *)(param_1 + 4) = (int)param_1[4] + 1;
              *(longlong *)(uVar5 + 0x10) = *(longlong *)(uVar5 + 0x10) + 1;
              **(char **)param_1[0x8c] = cVar2;
              *(longlong *)param_1[0x8c] = *(longlong *)param_1[0x8c] + 1;
            }
          }
          else if (bVar7 == 1) {
            param_1[5] = 0;
            *(undefined1 *)(param_1 + 7) = 0;
            *(undefined4 *)(param_1 + 6) = 0xffffffff;
            *(undefined4 *)((longlong)param_1 + 0x34) = 0;
            *(undefined1 *)((longlong)param_1 + 0x4c) = 0;
          }
          else if (bVar7 == 2) {
            if (cVar2 == ' ') {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 2;
            }
            else if (cVar2 == '#') {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x20;
            }
            else if (cVar2 == '+') {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 1;
            }
            else if (cVar2 == '-') {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 4;
            }
            else if (cVar2 == '0') {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 8;
            }
          }
          else {
            if (bVar7 == 3) {
              if (cVar2 == '*') {
                piVar1 = (int *)param_1[3];
                param_1[3] = (ulonglong)(piVar1 + 2);
                iVar3 = *piVar1;
                *(int *)((longlong)param_1 + 0x2c) = iVar3;
                if (iVar3 < 0) {
                  *(uint *)(param_1 + 5) = (uint)param_1[5] | 4;
                  *(int *)((longlong)param_1 + 0x2c) = -iVar3;
                }
LAB_140037d6d:
                cVar2 = '\x01';
              }
              else {
                puVar9 = (ulonglong *)((longlong)param_1 + 0x2c);
LAB_140037d18:
                cVar2 = FUN_140037720((longlong)param_1,(uint *)puVar9);
              }
            }
            else {
              if (bVar7 == 4) {
                *(undefined4 *)(param_1 + 6) = 0;
                goto LAB_140037ea9;
              }
              if (bVar7 == 5) {
                if (cVar2 == '*') {
                  piVar1 = (int *)param_1[3];
                  param_1[3] = (ulonglong)(piVar1 + 2);
                  iVar3 = *piVar1;
                  if (iVar3 < 0) {
                    iVar3 = -1;
                  }
                  *(int *)(param_1 + 6) = iVar3;
                  goto LAB_140037d6d;
                }
                puVar9 = param_1 + 6;
                goto LAB_140037d18;
              }
              if (bVar7 == 6) {
                uVar5 = FUN_1400383bc(param_1);
                cVar2 = (char)uVar5;
              }
              else {
                if (bVar7 != 7) {
                  return 0xffffffff;
                }
                uVar4 = FUN_140038b2c(param_1);
                cVar2 = (char)uVar4;
              }
            }
            if (cVar2 == '\0') {
              return 0xffffffff;
            }
          }
LAB_140037ea9:
          pcVar8 = (char *)param_1[2];
          cVar2 = *pcVar8;
        }
        if ((*(char *)((longlong)param_1 + 0x24) != '\0') &&
           (*(char *)((longlong)param_1 + 0x24) != '\a')) {
LAB_140037f2a:
          uVar5 = param_1[1];
          *(undefined1 *)(uVar5 + 0x30) = 1;
          *(undefined4 *)(uVar5 + 0x2c) = 0x16;
          plVar6 = (longlong *)param_1[1];
          goto LAB_140037f3d;
        }
        *(int *)(param_1 + 0x8d) = (int)param_1[0x8d] + 1;
        iVar3 = (int)param_1[0x8d];
      }
      uVar10 = (undefined4)param_1[4];
    }
  }
  return uVar10;
}


// FUN_140037f5c @ 140037f5c

undefined4 FUN_140037f5c(ulonglong *param_1)

{
  ushort uVar1;
  int *piVar2;
  char cVar3;
  int iVar4;
  undefined8 uVar5;
  ulonglong uVar6;
  longlong *plVar7;
  byte bVar8;
  ushort *puVar9;
  ulonglong *puVar10;
  undefined4 uVar11;
  
  plVar7 = (longlong *)param_1[1];
  uVar11 = 0xffffffff;
  if (param_1[0x8c] == 0) {
    *(undefined1 *)(plVar7 + 6) = 1;
    *(undefined4 *)((longlong)plVar7 + 0x2c) = 0x16;
LAB_140038215:
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,plVar7);
  }
  else {
    puVar9 = (ushort *)param_1[2];
    if (puVar9 == (ushort *)0x0) {
      *(undefined1 *)(plVar7 + 6) = 1;
      *(undefined4 *)((longlong)plVar7 + 0x2c) = 0x16;
      FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,(longlong *)param_1[1]);
      uVar11 = 0xffffffff;
    }
    else {
      iVar4 = (int)param_1[0x8d] + 1;
      *(int *)(param_1 + 0x8d) = iVar4;
      while (iVar4 != 2) {
        *(undefined4 *)(param_1 + 9) = 0;
        *(undefined1 *)((longlong)param_1 + 0x24) = 0;
        uVar1 = *puVar9;
        while( true ) {
          puVar9 = puVar9 + 1;
          param_1[2] = (ulonglong)puVar9;
          *(ushort *)((longlong)param_1 + 0x3a) = uVar1;
          if ((uVar1 == 0) || (iVar4 = (int)param_1[4], iVar4 < 0)) break;
          bVar8 = 0;
          if ((ushort)(uVar1 - 0x20) < 0x5b) {
            bVar8 = (&DAT_14005d0d1)[(ulonglong)(uVar1 - 0x20 & 0x7f) * 2];
          }
          bVar8 = (&DAT_14005d0d0)
                  [(ulonglong)((uint)bVar8 * 9 + (uint)*(byte *)((longlong)param_1 + 0x24) & 0x7f) *
                   2];
          *(byte *)((longlong)param_1 + 0x24) = bVar8;
          if (7 < bVar8) goto LAB_140038202;
          if (bVar8 == 0) {
            *(undefined1 *)((longlong)param_1 + 0x4c) = 1;
            uVar6 = param_1[0x8c];
            if (*(longlong *)(uVar6 + 0x10) == *(longlong *)(uVar6 + 8)) {
              if (*(char *)(uVar6 + 0x18) == '\0') {
                *(undefined4 *)(param_1 + 4) = 0xffffffff;
              }
              else {
                *(int *)(param_1 + 4) = iVar4 + 1;
              }
            }
            else {
              *(int *)(param_1 + 4) = iVar4 + 1;
              *(longlong *)(uVar6 + 0x10) = *(longlong *)(uVar6 + 0x10) + 1;
              **(ushort **)param_1[0x8c] = uVar1;
              *(longlong *)param_1[0x8c] = *(longlong *)param_1[0x8c] + 2;
            }
          }
          else if (bVar8 == 1) {
            param_1[5] = 0;
            *(undefined1 *)(param_1 + 7) = 0;
            *(undefined4 *)(param_1 + 6) = 0xffffffff;
            *(undefined4 *)((longlong)param_1 + 0x34) = 0;
            *(undefined1 *)((longlong)param_1 + 0x4c) = 0;
          }
          else if (bVar8 == 2) {
            if (uVar1 == 0x20) {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 2;
            }
            else if (uVar1 == 0x23) {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x20;
            }
            else if (uVar1 == 0x2b) {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 1;
            }
            else if (uVar1 == 0x2d) {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 4;
            }
            else if (uVar1 == 0x30) {
              *(uint *)(param_1 + 5) = (uint)param_1[5] | 8;
            }
          }
          else {
            if (bVar8 == 3) {
              if (uVar1 == 0x2a) {
                piVar2 = (int *)param_1[3];
                param_1[3] = (ulonglong)(piVar2 + 2);
                iVar4 = *piVar2;
                *(int *)((longlong)param_1 + 0x2c) = iVar4;
                if (iVar4 < 0) {
                  *(uint *)(param_1 + 5) = (uint)param_1[5] | 4;
                  *(int *)((longlong)param_1 + 0x2c) = -iVar4;
                }
LAB_140038101:
                cVar3 = '\x01';
              }
              else {
                puVar10 = (ulonglong *)((longlong)param_1 + 0x2c);
LAB_1400380ab:
                cVar3 = FUN_1400377b0((longlong)param_1,(uint *)puVar10);
              }
            }
            else {
              if (bVar8 == 4) {
                *(undefined4 *)(param_1 + 6) = 0;
                goto LAB_1400381aa;
              }
              if (bVar8 == 5) {
                if (uVar1 == 0x2a) {
                  piVar2 = (int *)param_1[3];
                  param_1[3] = (ulonglong)(piVar2 + 2);
                  iVar4 = *piVar2;
                  if (iVar4 < 0) {
                    iVar4 = -1;
                  }
                  *(int *)(param_1 + 6) = iVar4;
                  goto LAB_140038101;
                }
                puVar10 = param_1 + 6;
                goto LAB_1400380ab;
              }
              if (bVar8 == 6) {
                uVar6 = FUN_140038544(param_1);
                cVar3 = (char)uVar6;
              }
              else {
                if (bVar8 != 7) {
                  return 0xffffffff;
                }
                uVar5 = FUN_140038f30(param_1);
                cVar3 = (char)uVar5;
              }
            }
            if (cVar3 == '\0') {
              return 0xffffffff;
            }
          }
LAB_1400381aa:
          puVar9 = (ushort *)param_1[2];
          uVar1 = *puVar9;
        }
        if ((*(char *)((longlong)param_1 + 0x24) != '\0') &&
           (*(char *)((longlong)param_1 + 0x24) != '\a')) {
LAB_140038202:
          uVar6 = param_1[1];
          *(undefined1 *)(uVar6 + 0x30) = 1;
          *(undefined4 *)(uVar6 + 0x2c) = 0x16;
          plVar7 = (longlong *)param_1[1];
          goto LAB_140038215;
        }
        *(int *)(param_1 + 0x8d) = (int)param_1[0x8d] + 1;
        iVar4 = (int)param_1[0x8d];
      }
      uVar11 = (undefined4)param_1[4];
    }
  }
  return uVar11;
}


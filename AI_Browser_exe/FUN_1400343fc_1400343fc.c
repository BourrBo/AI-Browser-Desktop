// FUN_1400343fc @ 1400343fc

ulonglong FUN_1400343fc(undefined1 (*param_1) [32],ulonglong param_2,ulonglong param_3,
                       ulonglong param_4,FILE *param_5)

{
  uint *puVar1;
  undefined1 auVar2 [16];
  undefined1 auVar3 [16];
  FILE *_File;
  uint uVar4;
  int iVar5;
  ulong *puVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  undefined1 (*pauVar9) [32];
  ulonglong uVar10;
  ulonglong uVar11;
  
  _File = param_5;
  if ((param_3 != 0) && (param_4 != 0)) {
    if (param_1 != (undefined1 (*) [32])0x0) {
      if ((param_5 != (FILE *)0x0) &&
         (auVar2._8_8_ = 0, auVar2._0_8_ = param_3,
         param_4 <= SUB168((ZEXT816(0) << 0x40 | ZEXT816(0xffffffffffffffff)) / auVar2,0))) {
LAB_14003449a:
        if (((ulonglong)param_5->_base & 0x4c000000000) == 0) {
          param_5._0_4_ = 0x1000;
        }
        else {
          param_5._0_4_ = param_5->_charbuf;
        }
        uVar8 = param_3 * param_4;
        pauVar9 = param_1;
        uVar10 = param_2;
        do {
          if (uVar8 == 0) {
            return param_4;
          }
          if (((ulonglong)_File->_base & 0x4c000000000) == 0) {
LAB_14003455a:
            if (uVar8 < (uint)param_5) {
              uVar7 = FUN_140043644(_File);
              if ((int)uVar7 == -1) goto LAB_140034645;
              if (uVar10 == 0) goto LAB_14003461d;
              uVar8 = uVar8 - 1;
              uVar10 = uVar10 - 1;
              uVar11 = 1;
              (*pauVar9)[0] = (char)uVar7;
              param_5._0_4_ = _File->_charbuf;
            }
            else {
              uVar11 = uVar8 & 0xffffffff;
              if (0x7fffffff < uVar8) {
                uVar11 = 0x7fffffff;
              }
              if ((uint)param_5 != 0) {
                uVar11 = (ulonglong)(uint)((int)uVar11 - (int)(uVar11 % (ulonglong)(uint)param_5));
              }
              if (uVar10 < uVar11) {
LAB_14003461d:
                if (param_2 != 0xffffffffffffffff) {
                  FUN_140028d10(param_1,0,param_2);
                }
                puVar6 = __doserrno();
                *puVar6 = 0x22;
                goto LAB_140034440;
              }
              *(undefined4 *)&_File->_base = 0;
              _File->_ptr = *(char **)&_File->_cnt;
              uVar4 = _fileno(_File);
              iVar5 = FUN_14004452c(uVar4,(LPWSTR)pauVar9,(uint)uVar11);
              if (iVar5 == 0) {
                LOCK();
                puVar1 = (uint *)((longlong)&_File->_base + 4);
                *puVar1 = *puVar1 | 8;
                UNLOCK();
                goto LAB_140034645;
              }
              if (iVar5 < 0) goto LAB_140034640;
              uVar11 = (ulonglong)iVar5;
              uVar8 = uVar8 - uVar11;
              uVar10 = uVar10 - uVar11;
            }
          }
          else {
            uVar4 = *(uint *)&_File->_base;
            if (uVar4 == 0) goto LAB_14003455a;
            if ((int)uVar4 < 0) {
LAB_140034640:
              LOCK();
              puVar1 = (uint *)((longlong)&_File->_base + 4);
              *puVar1 = *puVar1 | 0x10;
              UNLOCK();
LAB_140034645:
              return (param_3 * param_4 - uVar8) / param_3;
            }
            uVar11 = (ulonglong)uVar4;
            if (uVar8 < (ulonglong)(longlong)(int)uVar4) {
              uVar11 = uVar8 & 0xffffffff;
            }
            if (uVar10 < uVar11) goto LAB_14003461d;
            if (uVar11 != 0) {
              if (pauVar9 != (undefined1 (*) [32])0x0) {
                if (_File->_ptr != (char *)0x0) {
                  FUN_140027850((undefined8 *)pauVar9,(undefined8 *)_File->_ptr,uVar11);
                  goto LAB_140034541;
                }
                FUN_140028d10(pauVar9,0,uVar10);
              }
              puVar6 = __doserrno();
              *puVar6 = 0x16;
              FUN_14002d030();
            }
LAB_140034541:
            *(int *)&_File->_base = *(int *)&_File->_base - (int)uVar11;
            uVar8 = uVar8 - uVar11;
            _File->_ptr = _File->_ptr + uVar11;
            uVar10 = uVar10 - uVar11;
          }
          pauVar9 = (undefined1 (*) [32])(*pauVar9 + uVar11);
        } while( true );
      }
      if (param_2 != 0xffffffffffffffff) {
        FUN_140028d10(param_1,0,param_2);
      }
      if ((param_5 != (FILE *)0x0) &&
         (auVar3._8_8_ = 0, auVar3._0_8_ = param_3,
         param_4 <= SUB168((ZEXT816(0) << 0x40 | ZEXT816(0xffffffffffffffff)) / auVar3,0)))
      goto LAB_14003449a;
    }
    puVar6 = __doserrno();
    *puVar6 = 0x16;
LAB_140034440:
    FUN_14002d030();
  }
  return 0;
}


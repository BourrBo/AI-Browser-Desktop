// underflow @ 140012770

/* Library Function - Single Match
    protected: virtual int __cdecl std::basic_filebuf<char,struct std::char_traits<char>
   >::underflow(void) __ptr64
   
   Library: Visual Studio 2012 Release */

int __thiscall
std::basic_filebuf<char,std::char_traits<char>_>::underflow
          (basic_filebuf<char,std::char_traits<char>_> *this)

{
  byte *pbVar1;
  uint uVar2;
  uint uVar3;
  
  pbVar1 = (byte *)**(undefined8 **)(this + 0x38);
  if ((pbVar1 == (byte *)0x0) || (pbVar1 + **(int **)(this + 0x50) <= pbVar1)) {
    uVar2 = (**(code **)(*(longlong *)this + 0x38))(this);
    uVar3 = 0xffffffff;
    if (uVar2 != 0xffffffff) {
      (**(code **)(*(longlong *)this + 0x20))(this,uVar2);
      uVar3 = uVar2;
    }
  }
  else {
    uVar3 = (uint)*pbVar1;
  }
  return uVar3;
}

